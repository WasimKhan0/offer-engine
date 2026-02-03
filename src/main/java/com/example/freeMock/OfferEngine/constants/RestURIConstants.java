package com.example.freeMock.OfferEngine.constants;

import lombok.experimental.UtilityClass;

@UtilityClass
public class RestURIConstants {
    public final String BASE_URI = "/api/v1/offers";

    public final String CREATE = "/create";


    public final String CREATE_BASIC_DETAILS =  CREATE + "/basic/details";
    public final String CREATE_PAYMENT_OPTIONS =  CREATE + "/payment/options";
    public final String CREATE_OFFER_RULES =  CREATE + "/offer/rules";

}
