package ru.yandex.practicum.filmorate.model;

import lombok.*;

import java.sql.Timestamp;
import java.time.LocalDate;

/**
 * Film.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Film {

    private long id;

    private String name;

    private String description;

    private LocalDate releaseDate;

    private int duration;

}
