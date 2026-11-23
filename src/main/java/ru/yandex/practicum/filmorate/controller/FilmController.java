package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.filmorate.dto.FilmCreateRequest;
import ru.yandex.practicum.filmorate.dto.FilmResponse;
import ru.yandex.practicum.filmorate.dto.FilmUpdateRequest;
import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.exception.NotFoundEntityException;
import ru.yandex.practicum.filmorate.service.FilmService;

import java.util.List;

@RestController
@RequestMapping("film")
@AllArgsConstructor

public class FilmController {

    private final FilmService filmService;


    @PostMapping("add")
    private ResponseEntity<CustomResponse> add(@RequestBody @Valid FilmCreateRequest request) {
        return ResponseEntity.ok(filmService.add(request));
    }

    @PutMapping("update")
    private ResponseEntity<CustomResponse> update(@RequestBody FilmUpdateRequest request) {
        try {
            return ResponseEntity.ok(filmService.update(request));
        }catch (NotFoundEntityException ex){
            return ResponseEntity.notFound().build();
        }

    }

    @GetMapping("get")
    public ResponseEntity<List<FilmResponse>> getAll() {
        return ResponseEntity.ok(filmService.getAll());
    }

}
