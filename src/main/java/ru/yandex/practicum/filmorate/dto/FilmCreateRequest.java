package ru.yandex.practicum.filmorate.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.*;
import lombok.*;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.validation.ReleaseDate;

import java.time.LocalDate;

/**
 * DTO for {@link Film}
 */
@JsonIgnoreProperties(ignoreUnknown = true)

public record FilmCreateRequest(

        @NotBlank(message = "{NOT_BLANK}")
        String name,
        @Size(message = "{DESCRIPTION_MAX_LIMIT}", max = 200)
        String description,
        @ReleaseDate
        LocalDate releaseDate,
        @NotNull(message = "{NOT_NULL}")
        @Positive(message = "{ONLY_POSITIVE_NUMBER}") Integer duration) {
}