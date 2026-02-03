package com.example.freeMock.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Objects;

@Slf4j
@Service
public class OCRNameMAtchService {

    // GOOD: A private, non-static field for the RestTemplate.
    private static RestTemplate restTemplate;

    public OCRNameMAtchService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public static Double getTextSimilarity(String input1, String input2) {
        log.info("Calling OCR for string similarity with input1: {}, input2: {}", input1, input2);
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        ResponseEntity<TextMatchResponse> response = null;
        try {
            String encodedInput1 = URLEncoder.encode(input1, StandardCharsets.UTF_8);
            String encodedInput2 = URLEncoder.encode(input2, StandardCharsets.UTF_8);

            String url = String.format("http://mlrecog-dp-qa.fcinternal.in" + "/api/v1/mlrecog/textMatcher/find?input1=%s&input2=%s", encodedInput1, encodedInput2);
            URI uri = new URI(url);


            HttpEntity<String> entity = new HttpEntity<>(headers);


            // Make the POST call
            response = restTemplate.exchange(
                    uri,
                    HttpMethod.POST,
                    entity,
                    TextMatchResponse.class
            );
            log.info("OCR text similarity Response {}", response);

            log.info("Response Body {}", response.getBody());
        } catch (URISyntaxException e) {
            log.error("URISyntaxException while calling OCR for string similarity", e);
            //            throw new SPGGenericClientServiceException(
            //                    SPGPartnerExceptionCode.POB_DOWNSTREAM_SYSTEM_FAILURE.errCode(),
            //                    SPGPartnerExceptionCode.POB_DOWNSTREAM_SYSTEM_FAILURE.errMsg());
        } catch (Exception e) {
            log.error("Exception while calling OCR for string similarity URL: {}", e);
            return 0.0; // Return a sensible default for failure
        }

        return Objects.requireNonNull(response.getBody()).getMatchPercentage() / 100;
    }


    @Data
    @NoArgsConstructor
    public static class TextMatchResponse {

        @JsonProperty("matching_score")
        @JsonDeserialize(using = PercentageDeserializer.class)
        private Double matchPercentage;

    }
    //The custom deserializer — PercentageDeserializer
    public static class PercentageDeserializer extends JsonDeserializer<Double> {

        @Override
        public Double deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            String value = p.getText().replace("%", "").trim();
            return Double.parseDouble(value);
        }
    }

}
