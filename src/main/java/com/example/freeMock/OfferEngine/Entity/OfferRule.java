package com.example.freeMock.OfferEngine.Entity;


import com.example.freeMock.OfferEngine.Enums.OfferRuleType;
import com.example.freeMock.OfferEngine.Enums.RuleStatus;
import lombok.*;

import javax.persistence.*;
import java.time.Instant;


@Entity
@Table(name = "offer_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OfferRule extends BaseEntity {

    @Column(name = "rule_id", nullable = false)
    private String ruleId;

    @Column(name = "offer_id", nullable = false)
    private String offerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private OfferRuleType type;

    // JSON stored as String (no dependency)
    @Column(name = "value", columnDefinition = "CLOB", nullable = false)
    private String value;

    @Column(name = "is_enabled")
    private boolean isEnabled;

}