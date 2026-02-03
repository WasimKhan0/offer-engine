package com.example.freeMock.OfferEngine.DTO.request.ValidateOffer;

import com.example.freeMock.OfferEngine.Entity.Offer;
import com.example.freeMock.OfferEngine.Enums.PaymentMode;
import com.example.freeMock.OfferEngine.iFeeEngine.PaymentInstrument;

import java.math.BigDecimal;

public class RuleContext {
    // request
    private String merchantId;
    private String customerId;
    private BigDecimal txnAmount;
    private PaymentMode paymentMode;
    private PaymentInstrument paymentInstrument;


    // computed
    private BigDecimal rawDiscount = BigDecimal.ZERO;
    private BigDecimal finalDiscount = BigDecimal.ZERO;

    // flags
    private boolean eligible = true;
    private String failureReason;
    private String failureMessage;

    // offer metadata
    private Offer offer;
}
