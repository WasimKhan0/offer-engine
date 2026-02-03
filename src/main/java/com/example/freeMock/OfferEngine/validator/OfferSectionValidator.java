package com.example.freeMock.OfferEngine.validator;

import com.example.freeMock.OfferEngine.DTO.request.CreateBasicDetailsRequest;
import com.example.freeMock.OfferEngine.Enums.OfferSection;
import lombok.extern.slf4j.Slf4j;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * Validator implementation for @ValidateOfferSection annotation.
 * Validates that the section in the request matches the expected section type.
 */
@Slf4j
public class OfferSectionValidator implements ConstraintValidator<ValidateOfferSection, CreateBasicDetailsRequest> {

    private OfferSection expectedSection;

    @Override
    public void initialize(ValidateOfferSection annotation) {
        this.expectedSection = annotation.value();
    }


    @Override
    public boolean isValid(CreateBasicDetailsRequest request, ConstraintValidatorContext context) {

        if (request == null || request.getSection() == null) {
            log.warn("Request or section is null");
            buildCustomMessage(context, "Section cannot be null");
            return false;
        }

        if (request.getSection() != expectedSection) {
            log.warn("Section mismatch - Expected: {}, Received: {}",
                    expectedSection, request.getSection());

            buildCustomMessage(
                    context,
                    String.format("Expected section '%s' but received '%s'",
                            expectedSection, request.getSection())
            );
            return false;
        }

        return true;
    }

    private void buildCustomMessage(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message)
                .addConstraintViolation();
    }
}
