package ru.yandex.practicum.filmorate.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.dto.FilmCreateRequest;
import ru.yandex.practicum.filmorate.dto.FilmResponse;
import ru.yandex.practicum.filmorate.dto.FilmUpdateRequest;
import ru.yandex.practicum.filmorate.exception.NotFoundEntityException;
import ru.yandex.practicum.filmorate.mapper.FilmMapper;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FilmServiceImpl implements FilmService {

    private final FilmMapper filmMapper;

    private static int GENERATED_ID = 0;

    private final List<Film> allFilms = new ArrayList<>();


    @Override
    public CustomResponse add(FilmCreateRequest request) {
        Film addedFilm = filmMapper.toEntity(request);
        GENERATED_ID += 1;
        addedFilm.setId(GENERATED_ID);
        allFilms.add(addedFilm);
        log.info("Added new film \n: {}", addedFilm);
        return CustomResponse.builder()
                .message(HttpStatus.OK.name())
                .build();
    }

    @Override
    public CustomResponse update(FilmUpdateRequest request) {
        Film film = getOneFilm(request.id());
        filmMapper.updateEntity(request, film);
        log.info("Updated film: {}", film);
        return CustomResponse.builder()
                .message(HttpStatus.OK.name())
                .build();
    }

    private Film getOneFilm(int id) {
        return allFilms.stream().
                filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(NotFoundEntityException::new);
    }

    @Override
    public List<FilmResponse> getAll() {
        log.debug("current film size {}", allFilms.size());
        return filmMapper.toResponses(allFilms);
    }

    public List<Film> getEntities() {
        return allFilms;
    }
}
