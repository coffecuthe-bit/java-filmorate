package ru.yandex.practicum.filmorate.controller;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
import ru.yandex.practicum.filmorate.dto.MalformedErrorsResponse;
import ru.yandex.practicum.filmorate.exception.FilmRotateException;

import java.time.LocalDate;
import java.util.*;

@RestControllerAdvice
@AllArgsConstructor
@Slf4j
public class ExceptionController {

    private final MessageSource ms;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MalformedErrorsResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, List<MalformedErrorResponse>> errors = new LinkedHashMap<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            MalformedErrorResponse error = MalformedErrorResponse.builder()
                    .code(toCode(fieldError.getCode()))
                    .message(fieldError.getDefaultMessage())
                    .build();

            errors.computeIfAbsent(fieldError.getField(), k -> new ArrayList<>()).add(error);
        }
        log.warn("Validate exception: {}", ex.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .toList());
        return ResponseEntity.badRequest().body(new MalformedErrorsResponse(errors));
    }

    private String toCode(String constraintCode) {
        return constraintCode == null ? "INVALID"
                : constraintCode.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase(Locale.ROOT);
    }

    @ExceptionHandler(FilmRotateException.class)
    public ResponseEntity<CustomResponse> handleNotFound(FilmRotateException ex) {
        String message = ms.getMessage(ex.getCodeName(), ex.getArgs(), LocaleContextHolder.getLocale());
        log.warn("FilmRotate warn : {}", ex.getMessage());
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

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomResponse> handleException(Exception ex) {
        log.error("Unknown exception", ex);
        String message = ms.getMessage("INTERNAL_ERROR", null, LocaleContextHolder.getLocale());
        return ResponseEntity.status(500).body(new CustomResponse(message, 500));
    }
}