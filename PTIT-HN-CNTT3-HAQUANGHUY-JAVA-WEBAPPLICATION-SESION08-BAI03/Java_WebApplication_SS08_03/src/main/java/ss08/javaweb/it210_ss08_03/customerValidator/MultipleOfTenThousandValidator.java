package ss08.javaweb.it210_ss08_03.customerValidator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand,Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if(value==null){
            return true;
        }
        if(value<0){
            return false;
        }
        return value%10000==0;
    }
}