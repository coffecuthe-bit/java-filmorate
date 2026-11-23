package ru.yandex.practicum.filmorate.mapper;

import ru.yandex.practicum.filmorate.dto.FilmCreateRequest;
import ru.yandex.practicum.filmorate.dto.FilmResponse;
import ru.yandex.practicum.filmorate.dto.FilmUpdateRequest;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.List;

public interface FilmMapper {


    FilmResponse toResponse(Film film);

    List<FilmResponse> toResponses(List<Film> allFilms);

    Film toEntity(FilmCreateRequest request);

    Film toEntity(FilmUpdateRequest request, int id);

    void updateEntity(FilmUpdateRequest request, Film film);
}
