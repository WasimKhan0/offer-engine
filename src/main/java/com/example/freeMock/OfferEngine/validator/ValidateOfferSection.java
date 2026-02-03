package com.example.freeMock.OfferEngine.validator;

import com.example.freeMock.OfferEngine.Enums.OfferSection;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * Custom annotation to validate that the request section matches the expected section type.
 * This eliminates the need for manual section validation in controllers.
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = OfferSectionValidator.class)
@Documented
public @interface ValidateOfferSection {
    /**
     * The expected section type for this request
     */
    OfferSection value();

    String message() default "Invalid section type for this API endpoint";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
