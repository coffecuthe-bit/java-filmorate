package ru.yandex.practicum.filmorate.mapper;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.dto.UserCreateRequest;
import ru.yandex.practicum.filmorate.dto.UserResponse;
import ru.yandex.practicum.filmorate.dto.UserUpdateRequest;
import ru.yandex.practicum.filmorate.model.User;
import java.util.List;

@Component
public class UserMapperImpl implements UserMapper {


    @Override
    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .login(user.getLogin())
                .birthday(user.getBirthday())
                .name(user.getName())
                .build();
    }

    @Override
    public List<UserResponse> toResponses(List<User> users) {
        return users.stream().map(this::toResponse).toList();
    }

    @Override
    public User toUser(UserCreateRequest request) {
        String name = (request.name() == null || request.name().isBlank())
                ? request.login()
                : request.name();
        return User.builder()
                .email(request.email())
                .login(request.login())
                .birthday(request.birthday())
                .name(name)
                .build();
    }

    @Override
    public void updateUser(UserUpdateRequest request, User updatedUser) {
        if (request.birthday() != null) {
            updatedUser.setBirthday(request.birthday());
        }

        if (request.email() != null) {
            updatedUser.setEmail(request.email());
        }

        if (request.login() != null) {
            updatedUser.setLogin(request.login());
        }

        if (request.name() != null && !request.name().isEmpty()) {
            updatedUser.setName(request.name());
        }

    }
}
