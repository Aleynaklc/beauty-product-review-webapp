package com.example.usermanagement;

import java.time.LocalDate;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;



@Component
public class MyCustomValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return UserInfo.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        UserInfo userInfo = (UserInfo) target;

        if (userInfo.getDateofBirth() != null) {
            LocalDate birthDate = userInfo.getDateofBirth();
            LocalDate maxDate = LocalDate.now().minusYears(150);

            if (birthDate.isBefore(maxDate)) {
                errors.rejectValue("dateofBirth", "maxAge.dateofBirth", "Age must not exceed 150 years.");
            }
        }
    }
}
