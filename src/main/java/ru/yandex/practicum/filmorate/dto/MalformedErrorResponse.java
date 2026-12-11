package ru.yandex.practicum.filmorate.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MalformedErrorResponse {

    private String code;

    private String message;
}
