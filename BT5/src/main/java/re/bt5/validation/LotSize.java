package re.bt5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = LotSizeValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface LotSize {
    String message() default "Lot size must be a multiple of 100";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    int value() default 100;
}