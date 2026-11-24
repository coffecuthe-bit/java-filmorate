package ru.yandex.practicum.filmorate.dto;

import jakarta.annotation.PostConstruct;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {

    private long id;

    private String login;

    private String email;

    private String password;

    private LocalDate birthday;

    private String name;


    @PostConstruct
    private void init() {
        if (name == null || name.isEmpty()) {
            name = login;
        }
    }
}
