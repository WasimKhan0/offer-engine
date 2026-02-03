package com.example.freeMock.OfferEngine.Repository;

import com.example.freeMock.OfferEngine.Entity.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OfferRepository extends JpaRepository<Offer, String> {
    Optional<Offer> findByOfferId(String offerId);
    boolean existsByOfferId(String offerId);
    boolean existsByOfferCode(String offerCode);

}
