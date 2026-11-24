package ru.yandex.practicum.filmorate.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BirthdayDayValidator extends DateValidator implements ConstraintValidator<BirthdayDate, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        if (!patternFits(value, context)) {
            return false;
        }

        LocalDate date;
        try {
            date = LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("{VALID_DATE}")
                    .addConstraintViolation();
            return false;
        }
        return !date.isAfter(LocalDate.now());
    }
}
