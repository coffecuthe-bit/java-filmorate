package ru.yandex.practicum.filmorate.controller;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.dto.MalformedErrorResponse;
import ru.yandex.practicum.filmorate.exception.FilmRotateException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@AllArgsConstructor
public class ExceptionController {

    private final MessageSource ms;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MalformedErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, List<String>> errorsMgs = new HashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errorsMgs.putIfAbsent(fieldError.getField(), new ArrayList<>());
            errorsMgs.get(fieldError.getField()).add(fieldError.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(new MalformedErrorResponse(errorsMgs));
    }

    @ExceptionHandler(FilmRotateException.class)
    public ResponseEntity<CustomResponse> handleNotFound(FilmRotateException ex) {
        String message = ms.getMessage(ex.getCodeName(), ex.getArgs(), LocaleContextHolder.getLocale());
        return ResponseEntity.status(404).body(new CustomResponse(message, 404));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<CustomResponse> handleUnreadable(HttpMessageNotReadableException ex) {
        boolean badDate = ex.getCause() instanceof InvalidFormatException e
                && LocalDate.class.equals(e.getTargetType());
        String key = badDate ? "LOCAL_DATE_TIME_PATTERN" : "JSON_MALFORMED";
        String message = ms.getMessage(key, null, LocaleContextHolder.getLocale());
        return ResponseEntity.badRequest().body(new CustomResponse(message, 400));
    }


}
