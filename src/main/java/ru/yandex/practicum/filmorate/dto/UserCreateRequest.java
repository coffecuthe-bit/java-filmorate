package ru.yandex.practicum.filmorate.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import ru.yandex.practicum.filmorate.validation.BirthdayDate;

import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserCreateRequest(
        @NotNull(message = "{NOT_NULL}")
        @NotEmpty(message = "{NOT_EMPTY}")
        @NotBlank(message = "{NOT_BLANK}")
        @Pattern(regexp = "^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$", message = "EMAIL_PATTERN")
        String email,

        @NotNull(message = "{NOT_NULL}")
        @NotEmpty(message = "{NOT_EMPTY}")
        @NotBlank(message = "{NOT_BLANK}")
        @Pattern(regexp = "^\\S+$", message = "LOGIN_PATTERN")
        String login,
        @BirthdayDate(message = "BIRTHDAY_PATTERN")
        LocalDate birthday,

        String name) {
}
