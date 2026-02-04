package com.example.freeMock.OfferEngine.service;

import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaResponse;
import com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest.MediaMetadata;
import com.example.freeMock.OfferEngine.Entity.OfferMediaAsset;
import com.example.freeMock.OfferEngine.Enums.MediaStatus;
import com.example.freeMock.OfferEngine.Enums.MediaType;
import com.example.freeMock.OfferEngine.Enums.OfferErrorCode;
import com.example.freeMock.OfferEngine.Repository.OfferMediaAssetRepository;
import com.example.freeMock.OfferEngine.exceptions.BusinessException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class MediaAssetService {

private final OfferMediaAssetRepository mediaAssetRepository;
     private final ObjectMapper objectMapper;
     private static final int MAX_RETRY_ATTEMPTS = 3;

    /**
     * Saves media assets or reuses existing ones, returns MediaDataWithIds for offer metadata.
     * This approach allows media reusability across multiple offers.
     * Uses MANDATORY propagation to ensure it runs within an existing transaction.
     */
//    @Transactional(propagation = Propagation.MANDATORY)
    public MediaResponse saveOrReuseMediaAssets(
            String entityCode,
            MediaResponse mediaData,
            String user) throws JsonProcessingException {

        MediaResponse.MediaResponseBuilder builder = MediaResponse.builder();

        // Process logo
        if (mediaData.getLogo() != null && mediaData.getLogo().getUrl() != null) {
            OfferMediaAsset logoAsset = saveOrReuseMediaAsset(
                    entityCode,
                    MediaType.LOGO,
                    mediaData.getLogo().getUrl(),
                    user
            );


            builder.logo(MediaResponse.MediaReference.builder()
                    .url(logoAsset.getMediaUrl())
                    .mediaId(logoAsset.getMediaId())
                    .build());

            log.info("Using logo media asset: {} ({})",
                    logoAsset.getMediaId(),
                    logoAsset.getId() != null ? "existing" : "new");
        }

        // Process banner
        if (mediaData.getBanners() != null && mediaData.getBanners().getUrl() != null) {
            OfferMediaAsset bannerAsset = saveOrReuseMediaAsset(
                    entityCode,
                    MediaType.BANNER,
                    mediaData.getBanners().getUrl(),
                    user
            );

            builder.banners(MediaResponse.MediaReference.builder()
                    .url(bannerAsset.getMediaUrl())
                    .mediaId(bannerAsset.getMediaId())
                    .build());

            log.info("Using banner media asset: {} ({})",
                    bannerAsset.getMediaId(),
                    bannerAsset.getId() != null ? "existing" : "new");
        }

        return builder.build();
    }


    /**
     * Saves a new media asset or reuses an existing one with the same URL
     */
    private OfferMediaAsset saveOrReuseMediaAsset(
            String entityCode,
            MediaType mediaType,
            String mediaUrl,
            String user) throws JsonProcessingException {

        // Check if media with this URL already exists
        Optional<OfferMediaAsset> existingMedia = mediaAssetRepository.findByMediaUrl(mediaUrl);

        if (existingMedia.isPresent()) {
            log.info("Reusing existing media asset: {} for URL: {}",

                    existingMedia.get().getMediaId(), mediaUrl);
            return existingMedia.get();
        }

        // Create new media asset
        return createMediaAssetWithRetry(entityCode, mediaType, mediaUrl, user);
    }

    /**
     * Creates a new media asset with retry logic for duplicate ID conflicts
     */
    private OfferMediaAsset createMediaAssetWithRetry(
            String entityCode,
            MediaType mediaType,
            String mediaUrl,
            String user) throws JsonProcessingException {

        for (int attempt = 1; attempt <= MAX_RETRY_ATTEMPTS; attempt++) {
            try {
                String mediaId = UUID.randomUUID().toString();

                // Check if media ID already exists
                if (mediaAssetRepository.findByMediaId(mediaId).isPresent()) {
                    log.warn("Media ID {} already exists, retrying... (attempt {}/{})",
                            mediaId, attempt, MAX_RETRY_ATTEMPTS);
                    continue;
                }

                // Build media metadata
                MediaMetadata metadata = extractMediaMetadata(mediaUrl, mediaType);
                String metadataJson = objectMapper.writeValueAsString(metadata);

                OfferMediaAsset asset = OfferMediaAsset.builder()
                        .mediaId(mediaId)
                        .entityCode(entityCode)
                        .mediaType(mediaType)
                        .mediaUrl(mediaUrl)
                        .status(MediaStatus.DRAFT)
                        .metadata(metadataJson)
                        .build();

                OfferMediaAsset savedAsset = mediaAssetRepository.save(asset);
                log.info("Created new media asset: {} for type: {}", savedAsset.getMediaId(), mediaType);

                return savedAsset;
            } catch (Exception e) {
                if (attempt == MAX_RETRY_ATTEMPTS) {
                    log.error("Failed to create media asset after {} attempts", MAX_RETRY_ATTEMPTS, e);
                    throw new BusinessException(
                            OfferErrorCode.MEDIA_ASSET_CREATION_FAILED.code(),
                            "Failed to create media asset",
                            "Unable to create media asset. Please try again."
                    );
                }
                log.warn("Attempt {} failed, retrying...", attempt);
            }
        }

        throw new BusinessException(
                OfferErrorCode.MEDIA_ASSET_CREATION_FAILED.code(),
                "Failed to create media asset after retries",
                "Unable to create media asset. Please try again."
        );
    }

    /**
     * Extracts metadata from media URL (can be enhanced with actual image processing)
     */
    private MediaMetadata extractMediaMetadata(String mediaUrl, MediaType mediaType) {
        return MediaMetadata.builder()
                .fileName(extractFileName(mediaUrl))
                .mimeType(detectMimeType(mediaUrl))
                .theme("default")
                .cdnProvider(detectCdnProvider(mediaUrl))
                .build();
    }
    /**
     * Retrieves media assets by their IDs (for getting full media details from offer metadata)
     */
//    @Transactional(readOnly = true)
    public List<OfferMediaAsset> getMediaAssetsByIds(List<String> mediaIds) {
        if (mediaIds == null || mediaIds.isEmpty()) {
            log.warn("Empty media IDs list provided");
            return List.of();
        }

        List<OfferMediaAsset> assets = mediaAssetRepository.findByMediaIdIn(mediaIds);
        log.debug("Retrieved {} media assets for {} IDs", assets.size(), mediaIds.size());

        return assets;
    }



    /**
     * Extracts file name from URL
     */
    private String extractFileName(String url) {
        if (url == null || url.isEmpty()) {
            return "unknown";
        }
        String[] parts = url.split("/");
        return parts[parts.length - 1];
    }


    /**
     * Detects MIME type from URL extension
     */
    private String detectMimeType(String url) {
        if (url == null) return "image/unknown";

        String lowerUrl = url.toLowerCase();
        if (lowerUrl.endsWith(".png")) return "image/png";
        if (lowerUrl.endsWith(".jpg") || lowerUrl.endsWith(".jpeg")) return "image/jpeg";
        if (lowerUrl.endsWith(".webp")) return "image/webp";
        if (lowerUrl.endsWith(".svg")) return "image/svg+xml";
        if (lowerUrl.endsWith(".gif")) return "image/gif";

        return "image/unknown";
    }

    /**
     * Detects CDN provider from URL
     */
    private String detectCdnProvider(String url) {
        if (url == null) return "unknown";

        String lowerUrl = url.toLowerCase();
        if (lowerUrl.contains("cloudinary")) return "cloudinary";
        if (lowerUrl.contains("s3.amazonaws")) return "aws-s3";
        if (lowerUrl.contains("cdn.fc.com")) return "freecharge-cdn";
        if (lowerUrl.contains("cloudfront")) return "cloudfront";
        if (lowerUrl.contains("azure")) return "azure-cdn";
        if (lowerUrl.contains("googleusercontent")) return "google-cloud";

        return "unknown";
    }

}
