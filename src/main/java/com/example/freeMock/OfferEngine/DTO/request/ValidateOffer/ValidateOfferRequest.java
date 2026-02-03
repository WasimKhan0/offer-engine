package com.example.freeMock.OfferEngine.DTO.request.ValidateOffer;

import com.example.freeMock.OfferEngine.Enums.PaymentMode;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ValidateOfferRequest {
    private String merchantId;
    private String couponCode;   // promo
    private String offerId;
    private String customerId;
    private BigDecimal txnAmount;
    private PaymentMode paymentMode;
//    private PaymentInstrument paymentInstrument;
}
