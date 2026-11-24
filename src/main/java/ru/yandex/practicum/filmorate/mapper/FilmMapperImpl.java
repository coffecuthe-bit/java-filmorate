package ru.yandex.practicum.filmorate.mapper;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.dto.FilmCreateRequest;
import ru.yandex.practicum.filmorate.dto.FilmResponse;
import ru.yandex.practicum.filmorate.dto.FilmUpdateRequest;
import ru.yandex.practicum.filmorate.model.Film;

import java.time.LocalDate;
import java.util.List;

import static ru.yandex.practicum.filmorate.validation.ReleaseDateValidator.CINEMA_BIRTHDAY;

@Component
public class FilmMapperImpl implements FilmMapper {
    @Override
    public FilmResponse toResponse(Film film) {
        return FilmResponse.builder()
                .id(film.getId())
                .name(film.getName())
                .description(film.getDescription())
                .releaseDate(film.getReleaseDate())
                .duration(film.getDuration())
                .build();
    }

    @Override
    public List<FilmResponse> toResponses(List<Film> allFilms) {
        return allFilms.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public Film toEntity(FilmCreateRequest request) {
        LocalDate localDateTime = null;
        if (request.releaseDate() != null) {
            localDateTime = LocalDate.parse(request.releaseDate());
        }
        return Film.builder()
                .name(request.name())
                .description(request.description())
                .releaseDate(localDateTime)
                .duration(request.duration())
                .build();
    }

    @Override
    public void updateEntity(FilmUpdateRequest request, Film film) {
        if (request.description() != null && !request.description().isEmpty())
            film.setDescription(request.description());
        if (request.name() != null && !request.name().isEmpty())
            film.setName(request.name());
        if (request.duration() != null)
            film.setDuration(request.duration());
        if (request.releaseDate() != null && request.releaseDate().isBefore(CINEMA_BIRTHDAY))
            film.setReleaseDate(request.releaseDate());
    }
}
