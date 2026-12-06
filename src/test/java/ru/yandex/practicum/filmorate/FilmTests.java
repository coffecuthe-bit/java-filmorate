package ru.yandex.practicum.filmorate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import ru.yandex.practicum.filmorate.controller.FilmController;
import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.service.FilmService;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebMvcTest(FilmController.class)
public class FilmTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FilmService filmService;

    @Test
    @DisplayName("POST /film с корректными данными возвращает 200")
    public void addValidFilm() throws Exception {
        given(filmService.add(any())).willReturn(new CustomResponse("Фильм добавлен", 200));

        mockMvc.perform(post("/films")
                        .content(filmJson("Криминальное чтиво", "История нескольких преступников",
                                "1994-05-21", 154))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /film с пустым телом возвращает 400")
    public void addEmptyBody() throws Exception {
        mockMvc.perform(post("/films")
                        .content("")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /film без полей возвращает 400 с ошибками по name и duration")
    public void addNullFields() throws Exception {
        mockMvc.perform(post("/films")
                        .content("{}")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.name", hasSize(1)))
                .andExpect(jsonPath("$.error.duration", hasSize(1)));
    }

    @Test
    @DisplayName("POST /film с пустым названием возвращает 400")
    public void addBlankName() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("", null, "1994-05-21", 154))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.name", hasSize(1)));
    }

    @Test
    @DisplayName("Описание ровно 200 символов проходит валидацию")
    public void addDescriptionExactly200Chars() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Фильм", "а".repeat(200), "1994-05-21", 154))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Описание длиннее 200 символов отклоняется")
    public void addDescription201Chars() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Фильм", "а".repeat(201), "1994-05-21", 154))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.description", hasSize(1)));
    }

    @Test
    @DisplayName("Дата релиза 28.12.1895 (день рождения кино) проходит валидацию")
    public void addReleaseDateExactlyCinemaBirthday() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Прибытие поезда", null, "1895-12-28", 1))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Дата релиза 27.12.1895 отклоняется")
    public void addReleaseDateBeforeCinemaBirthday() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Прибытие поезда", null, "1895-12-27", 1))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.releaseDate", hasSize(1)));
    }

    @Test
    @DisplayName("Нулевая продолжительность отклоняется")
    public void addZeroDuration() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Фильм", null, "1994-05-21", 0))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.duration", hasSize(1)));
    }

    @Test
    @DisplayName("Отрицательная продолжительность отклоняется")
    public void addNegativeDuration() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Фильм", null, "1994-05-21", -100))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.duration", hasSize(1)));
    }

    @Test
    @DisplayName("Некорректный формат даты релиза возвращает 400")
    public void addMalformedReleaseDate() throws Exception {
        mockMvc.perform(post("/films")
                        .content(filmJson("Фильм", null, "21.05.1994", 154))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /film с корректными данными возвращает 200")
    public void updateValidFilm() throws Exception {
        given(filmService.update(any())).willReturn(new CustomResponse("Фильм обновлён", 200));

        mockMvc.perform(put("/films")
                        .content(filmJson("Криминальное чтиво (обновлено)", null, "1994-05-21", 154)
                                .replaceFirst("\\{", "{\"id\":1,"))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("PUT /film без id возвращает 400")
    public void updateWithoutId() throws Exception {
        mockMvc.perform(put("/films")
                        .content(filmJson("Без id", null, null, null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.id", hasSize(1)));
    }

    @Test
    @DisplayName("PUT /film с невалидными полями возвращает 400")
    public void updateInvalidFilm() throws Exception {
        mockMvc.perform(put("/films")
                        .content(filmJson("", null, "1895-12-27", 0)
                                .replaceFirst("\\{", "{\"id\":1,"))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /film возвращает 200")
    public void getAll() throws Exception {
        mockMvc.perform(get("/films"))
                .andExpect(status().isOk());
    }

    private String filmJson(String name, String description, String releaseDate, Integer duration) {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"name\":\"").append(name).append("\"");
        if (description != null) {
            sb.append(",\"description\":\"").append(description).append("\"");
        }
        if (releaseDate != null) {
            sb.append(",\"releaseDate\":\"").append(releaseDate).append("\"");
        }
        if (duration != null) {
            sb.append(",\"duration\":").append(duration);
        }
        return sb.append("}").toString();
    }
}
