package com.example.freeMock.OfferEngine.Repository;

import com.example.freeMock.OfferEngine.Entity.OfferRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OfferRuleRepository extends JpaRepository<OfferRule,String> {
    void deleteByOfferId(String offerId);

    List<OfferRule> findByOfferId(String offerId);
}
