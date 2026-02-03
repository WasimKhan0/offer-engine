package com.example.freeMock.OfferEngine.Repository;

import com.example.freeMock.OfferEngine.Entity.OfferPaymentCondition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OfferPaymentConditionRepository extends JpaRepository<OfferPaymentCondition,String> {
    public void deleteByOfferId(String offerId);
}
