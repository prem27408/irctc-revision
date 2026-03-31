package com.substring.irctc.irctc_backend_revision.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CoachValidator implements ConstraintValidator<ValidCoach,Integer> {

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext constraintValidatorContext) {
        //logic->validation
        System.out.println("Validating coach number");
        if(value>=10){
            return true;
        }
        return false;
    }
}
