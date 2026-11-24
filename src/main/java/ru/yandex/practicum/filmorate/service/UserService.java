package ru.yandex.practicum.filmorate.service;

import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.dto.UserCreateRequest;
import ru.yandex.practicum.filmorate.dto.UserResponse;
import ru.yandex.practicum.filmorate.dto.UserUpdateRequest;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUser();

    CustomResponse create(UserCreateRequest request);

    CustomResponse update(UserUpdateRequest request);
}
