package com.example.freeMock.OfferEngine.DTO.request.OfferRules;

import com.example.freeMock.OfferEngine.Enums.OfferRuleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RuleRequest {
    private OfferRuleType ruleType;
    private RuleValue ruleValue;
}
