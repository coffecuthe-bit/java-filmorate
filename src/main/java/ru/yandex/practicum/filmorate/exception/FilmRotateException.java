package ru.yandex.practicum.filmorate.exception;

import lombok.Getter;
import ru.yandex.practicum.filmorate.enumirate.ErrorCode;

public class FilmRotateException extends RuntimeException {
    @Getter
    private final Object[] args;
    private final ErrorCode code;

    public FilmRotateException(ErrorCode code, Object... args) {
        this.code = code;
        this.args = args;
    }

    public String getCodeName() {
        return code.name();
    }
}

