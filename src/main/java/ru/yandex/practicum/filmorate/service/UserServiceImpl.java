package ru.yandex.practicum.filmorate.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.dto.UserCreateRequest;
import ru.yandex.practicum.filmorate.dto.UserResponse;
import ru.yandex.practicum.filmorate.dto.UserUpdateRequest;
import ru.yandex.practicum.filmorate.enumirate.ErrorCode;
import ru.yandex.practicum.filmorate.exception.FilmRotateException;
import ru.yandex.practicum.filmorate.mapper.UserMapper;
import ru.yandex.practicum.filmorate.model.User;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final List<User> users = new ArrayList<>();

    private static int GENERATED_ID = 0;

    private final UserMapper userMapper;

    @Override
    public List<UserResponse> getAllUser() {
        return userMapper.toResponses(users);
    }

    @Override
    public CustomResponse create(UserCreateRequest request) {
        User createdUser = userMapper.toUser(request);
        GENERATED_ID += 1;
        createdUser.setId(GENERATED_ID);

        log.info("Create new user {}", createdUser);
        users.add(createdUser);
        return CustomResponse.builder()
                .message(HttpStatus.OK.name())
                .code(200)
                .build();
    }

    @Override
    public CustomResponse update(UserUpdateRequest request) {
        User updatedUser = getOneUser(request.id());
        userMapper.updateUser(request, updatedUser);
        log.info("Updated user: {}", updatedUser);
        return CustomResponse.builder()
                .message(HttpStatus.OK.name())
                .code(200)
                .build();
    }

    private User getOneUser(Long id) {
        return users.stream().
                filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(() -> new FilmRotateException(ErrorCode.NOT_FOUND_ID, id));
    }


}
