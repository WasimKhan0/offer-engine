package com.example.freeMock.OfferEngine.dao;

import com.example.freeMock.OfferEngine.Entity.OfferRule;
import com.example.freeMock.OfferEngine.Repository.OfferRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OfferRuleDao {

    private final OfferRuleRepository repository;

    public void deleteByOfferId(String offerId) {
        repository.deleteByOfferId(offerId);
    }

    public void saveAll(List<OfferRule> rules) {
        repository.saveAll(rules);
    }
}
