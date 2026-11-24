package ru.yandex.practicum.filmorate.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.*;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.validation.ReleaseDate;

/**
 * DTO for {@link Film}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record FilmCreateRequest(
        @NotNull(message = "{NOT_NULL}")
        @NotEmpty(message = "{NOT_EMPTY}")
        @NotBlank(message = "{NOT_BLANK}")
        String name,
        @Size(message = "{DESCRIPTION_MAX_LIMIT}", max = 200)
        String description,
        @ReleaseDate
        String releaseDate,
        @NotNull(message = "{NOT_NULL}")
        @Positive(message = "{ONLY_POSITIVE_NUMBER}") Integer duration) {
}