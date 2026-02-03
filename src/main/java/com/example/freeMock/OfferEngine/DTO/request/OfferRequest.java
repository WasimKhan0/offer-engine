package com.example.freeMock.OfferEngine.DTO.request;

import com.example.freeMock.OfferEngine.Enums.OfferSection;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Base interface for all offer creation requests.
 * Ensures consistent structure across different section requests.
 */
public interface OfferRequest {
    OfferSection getSection();
    JsonNode getSectionData();
}