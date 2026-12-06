package ru.yandex.practicum.filmorate.service;

import ru.yandex.practicum.filmorate.dto.FilmCreateRequest;
import ru.yandex.practicum.filmorate.dto.FilmResponse;
import ru.yandex.practicum.filmorate.dto.FilmUpdateRequest;

import java.util.List;

public interface FilmService {

    FilmResponse add(FilmCreateRequest request);

    FilmResponse update(FilmUpdateRequest request);

    List<FilmResponse> getAll();
}
