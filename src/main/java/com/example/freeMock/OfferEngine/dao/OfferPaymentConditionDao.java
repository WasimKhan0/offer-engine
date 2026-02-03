package com.example.freeMock.OfferEngine.dao;

import com.example.freeMock.OfferEngine.Entity.OfferPaymentCondition;
import com.example.freeMock.OfferEngine.Repository.OfferPaymentConditionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OfferPaymentConditionDao {

    private final OfferPaymentConditionRepository repository;

    public void deleteByOfferId(String offerId) {
        repository.deleteByOfferId(offerId);
    }

    public void saveAll(List<OfferPaymentCondition> conditions) {
        repository.saveAll(conditions);
    }
}
