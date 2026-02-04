package com.example.freeMock.OfferEngine.Repository;

import com.example.freeMock.OfferEngine.Entity.OfferMediaAsset;
import com.example.freeMock.OfferEngine.Enums.MediaStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OfferMediaAssetRepository extends JpaRepository<OfferMediaAsset, Long> {

    Optional<OfferMediaAsset> findByMediaId(String mediaId);

    List<OfferMediaAsset> findByEntityCode(String entityCode);

    List<OfferMediaAsset> findByEntityCodeAndMediaType(String entityCode, MediaType mediaType);

    List<OfferMediaAsset> findByMediaIdIn(List<String> mediaIds);

    boolean existsByMediaUrl(String mediaUrl);

    Optional<OfferMediaAsset> findByMediaUrl(String mediaUrl);

    @Query("SELECT m FROM OfferMediaAsset m WHERE m.entityCode = :entityCode AND m.status = :status")
    List<OfferMediaAsset> findByEntityCodeAndStatus(@Param("entityCode") String entityCode,
                                                    @Param("status") MediaStatus status);
}