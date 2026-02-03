package com.example.freeMock.OfferEngine.dao;

import com.example.freeMock.OfferEngine.Entity.Offer;
import com.example.freeMock.OfferEngine.Repository.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OfferDao {

    private final OfferRepository offerRepository;

    public void save(Offer offer) {
        offerRepository.save(offer);
    }

    public Optional<Offer> getByOfferId(String offerId) {
        return Optional.ofNullable(offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Offer not found")));
    }

    public boolean exists(String offerId) {
        return offerRepository.existsById(offerId);
    }
    public boolean existsByOfferId(String offerId) {
        return offerRepository.existsByOfferId(offerId);
    }

    public boolean getByOfferCode(String offerCode){return offerRepository.existsByOfferCode(offerCode);}
}