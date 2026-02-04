package com.example.freeMock.OfferEngine.DTO.request.paymentOptions;


import com.example.freeMock.OfferEngine.Enums.ConditionType;
import com.example.freeMock.OfferEngine.Enums.PaymentMode;
import com.sun.istack.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentOptionsSectionData {

    @NotNull
    private List<PaymentCondition> paymentConditions;

    @Data
    public static class PaymentCondition {
        private String offerId;  // optional or redundant here, depends on usage
        private PaymentMode paymentMode;
        private ConditionType conditionType;
        private List<String> conditionValue;
    }
}
