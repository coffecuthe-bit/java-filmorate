package ru.yandex.practicum.filmorate.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class ReleaseDateValidator extends DateValidator implements ConstraintValidator<ReleaseDate, String> {

    public static final LocalDate CINEMA_BIRTHDAY = LocalDate.of(1895, 12, 28);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        LocalDate date;
        if (!patternFits(value, context))
            return false;

        try {
            date = LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("{VALID_DATE}")
                    .addConstraintViolation();
            return false;
        }
        return !date.isBefore(CINEMA_BIRTHDAY);
    }
}
