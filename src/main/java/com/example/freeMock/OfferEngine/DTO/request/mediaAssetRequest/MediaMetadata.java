package com.example.freeMock.OfferEngine.DTO.request.mediaAssetRequest;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MediaMetadata {
    private String fileName;
    private Long fileSize; // in bytes
    private String mimeType; // image/png, image/jpeg
    private Integer width;
    private Integer height;
    private String aspectRatio; // 16:9, 1:1, etc.
    private String theme; // light, dark, etc.
    private String cdnProvider; // cloudinary, S3, etc.
}