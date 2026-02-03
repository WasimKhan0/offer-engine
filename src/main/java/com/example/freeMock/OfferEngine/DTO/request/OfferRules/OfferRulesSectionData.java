package com.example.freeMock.OfferEngine.DTO.request.OfferRules;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OfferRulesSectionData {
    private List<RuleRequest> rules;
}
