package com.example.freeMock.OfferEngine.impl.PaymentInstrument;

import com.example.freeMock.OfferEngine.Enums.PaymentMode;
import com.example.freeMock.OfferEngine.iFeeEngine.PaymentInstrument;

public class UpiInstrument implements PaymentInstrument
{
    private String vpa;
    private String app;

    public PaymentMode getMode(){
            return  PaymentMode.UPI;
    }
}
