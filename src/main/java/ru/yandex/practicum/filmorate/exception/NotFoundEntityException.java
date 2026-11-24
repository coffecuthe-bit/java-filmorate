package ru.yandex.practicum.filmorate.exception;

import ru.yandex.practicum.filmorate.enumirate.ErrorCode;

public class NotFoundEntityException extends FilmRotateException {

    public NotFoundEntityException() {
        super(ErrorCode.NOT_FOUND_ID);
    }

    public NotFoundEntityException(ErrorCode code, Object... args) {
        super(code, args);
    }

}
