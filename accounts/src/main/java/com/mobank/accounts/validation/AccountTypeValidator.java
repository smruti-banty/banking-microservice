package com.mobank.accounts.validation;

import com.mobank.accounts.constant.AccountType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AccountTypeValidator implements ConstraintValidator<ValidAccountType, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null)
            return false;

        var types = AccountType.values();

        for (var type : types) {
            if (value.equals(type.name()))
                return true;
        }

        return false;
    }
}
