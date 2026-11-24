package ru.yandex.practicum.filmorate.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import ru.yandex.practicum.filmorate.validation.ReleaseDate;

import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FilmUpdateRequest(

        @NotNull(message = "{NOT_NULL}")
        Integer id,

        String name,

        @Size(message = "{DESCRIPTION_MAX_LIMIT}", max = 200)
        String description,

        @ReleaseDate
        LocalDate releaseDate,

        @Positive(message = "{ONLY_POSITIVE_NUMBER}")
        Integer duration) {
}
