package ru.yandex.practicum.filmorate.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.*;
import lombok.ToString;
import org.hibernate.validator.constraints.Range;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.validation.ReleaseDate;

import java.time.LocalDate;

/**
 * DTO for {@link Film}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record FilmCreateRequest(
        @NotNull(message = "The name cannot be null")
        @NotEmpty(message = "The name cannot be empty")
        @NotBlank(message = "The name cannot be blank")
        String name,
        @Size(message = "The description must not exceed 200 characters", max = 200)
        String description,
        @ReleaseDate
        LocalDate releaseDate,
        @NegativeOrZero(message = "The duration of the film must be a positive number.")
        @Range int duration) {
}