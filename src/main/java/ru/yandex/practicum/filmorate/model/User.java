package ru.yandex.practicum.filmorate.model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private long id;

    private String email;

    private String login;

    private String password;

    private LocalDate birthday;

    private String name;

    @Override
    public String toString() {
        return "\n User{" +
                "login='" + login + '\'' +
                ", email='" + email + '\'' +
                ", id=" + id +
                ", birthday=" + birthday +
                ", name='" + name + '\'' +
                '}';
    }
}
