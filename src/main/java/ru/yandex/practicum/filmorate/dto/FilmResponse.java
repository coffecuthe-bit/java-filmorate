package ru.yandex.practicum.filmorate.dto;

import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class FilmResponse {
    private long id;

    private String name;

    private String description;

    private LocalDate releaseDate;

    private int duration;
}
