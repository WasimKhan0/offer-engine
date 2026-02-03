package com.example.freeMock.OfferEngine.Entity;

import com.example.freeMock.OfferEngine.Enums.ConditionType;
import com.example.freeMock.OfferEngine.Enums.PaymentMode;
import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "offer_payment_conditions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OfferPaymentCondition extends BaseEntity {

   @Column(name = "offer_id", nullable = false)
    private String offerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode", nullable = false)
    private PaymentMode paymentMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "condition_type", nullable = false)
    private ConditionType conditionType;

    @Column(name = "condition_value", columnDefinition = "jsonb", nullable = false)
    private String conditionValue;


}