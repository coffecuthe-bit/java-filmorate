package ru.yandex.practicum.filmorate.dto;

import java.time.LocalDate;

public record FilmUpdateRequest(
        int id,
        String name,
        String description,
        LocalDate releaseDate,
        Integer duration) {
}
