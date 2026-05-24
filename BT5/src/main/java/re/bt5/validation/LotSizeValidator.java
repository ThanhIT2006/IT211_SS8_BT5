package re.bt5.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LotSizeValidator implements ConstraintValidator<LotSize, Integer> {
    private int lotSize;
    @Override
    public void initialize(LotSize constraintAnnotation) {
        this.lotSize = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return value == null || value % lotSize == 0;
    }
}