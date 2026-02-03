package com.example.freeMock.OfferEngine.DTO.request.OfferRules;

import com.example.freeMock.OfferEngine.Enums.RuleStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public  class RuleValue {
    private RuleStatus ruleStatus;
    private BigDecimal value;
}
