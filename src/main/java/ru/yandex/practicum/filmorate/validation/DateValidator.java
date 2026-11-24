package ru.yandex.practicum.filmorate.validation;

import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class DateValidator {

    private final Pattern datePatter = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    protected boolean patternFits(String value, ConstraintValidatorContext context) {
        if (!datePatter.matcher(value).matches()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("{LOCAL_DATE_TIME_PATTERN}")
                    .addConstraintViolation();
            return false;
        }
        return true;
    }

}
