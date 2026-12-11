package ru.yandex.practicum.filmorate.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomResponse {

    private String message;

    private int code = 200;
}
