package ru.yandex.practicum.filmorate.mapper;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.dto.FilmCreateRequest;
import ru.yandex.practicum.filmorate.dto.FilmResponse;
import ru.yandex.practicum.filmorate.dto.FilmUpdateRequest;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.List;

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
        return Film.builder()
                .name(request.name())
                .description(request.description())
                .releaseDate(request.releaseDate())
                .duration(request.duration())
                .build();
    }

    @Override
    public Film toEntity(FilmUpdateRequest request, int id) {
        return null;
    }

    @Override
    public void updateEntity(FilmUpdateRequest request, Film film) {

    }
}
