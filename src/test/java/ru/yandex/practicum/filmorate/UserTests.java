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
import ru.yandex.practicum.filmorate.controller.UserController;
import ru.yandex.practicum.filmorate.dto.CustomResponse;
import ru.yandex.practicum.filmorate.service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebMvcTest(UserController.class)
public class UserTests {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    @DisplayName("POST /user с корректными данными возвращает 200")
    public void createValidUser() throws Exception {
        given(userService.create(any())).willReturn(new CustomResponse("Пользователь создан", 200));

        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "vincent", "Винсент Вега", "1960-01-01", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /user без имени возвращает 200 — имя необязательно")
    public void createUserWithoutName() throws Exception {
        given(userService.create(any())).willReturn(new CustomResponse("Пользователь создан", 200));

        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "vincent", null, "1960-01-01", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /user с пустым телом возвращает 400")
    public void createEmptyBody() throws Exception {
        mockMvc.perform(post("/users")
                        .content("")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /user без полей возвращает 400 с ошибками по email и login")
    public void createNullFields() throws Exception {
        mockMvc.perform(post("/users")
                        .content("{}")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.email").isNotEmpty())
                .andExpect(jsonPath("$.error.login").isNotEmpty());
    }

    @Test
    @DisplayName("Email без символа @ отклоняется")
    public void createEmailWithoutAt() throws Exception {
        mockMvc.perform(post("/users")
                        .content(userJson("это-неправильный-эмейл", "vincent", null, "1960-01-01", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.email", hasSize(1)));
    }

    @Test
    @DisplayName("Пустой email отклоняется")
    public void createBlankEmail() throws Exception {
        mockMvc.perform(post("/users")
                        .content(userJson("", "vincent", null, "1960-01-01", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.email").isNotEmpty());
    }

    @Test
    @DisplayName("Логин с пробелами отклоняется")
    public void createLoginWithSpaces() throws Exception {
        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "vincent vega", null, "1960-01-01", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.login", hasSize(1)));
    }

    @Test
    @DisplayName("Пустой логин отклоняется")
    public void createBlankLogin() throws Exception {
        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "", null, "1960-01-01", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.login").isNotEmpty());
    }

    @Test
    @DisplayName("Дата рождения в будущем отклоняется")
    public void createBirthdayInFuture() throws Exception {
        String futureBirthday = LocalDate.now().plusDays(1).format(DATE_FORMAT);

        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "vincent", null, futureBirthday, null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.birthday", hasSize(1)));
    }

    @Test
    @DisplayName("Дата рождения сегодня проходит валидацию")
    public void createBirthdayToday() throws Exception {
        given(userService.create(any())).willReturn(new CustomResponse("Пользователь создан", 200));
        String today = LocalDate.now().format(DATE_FORMAT);

        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "vincent", null, today, null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Некорректный формат даты рождения возвращает 400")
    public void createMalformedBirthday() throws Exception {
        mockMvc.perform(post("/users")
                        .content(userJson("user@example.com", "vincent", null, "01.01.1960", null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /user с корректными данными возвращает 200")
    public void updateValidUser() throws Exception {
        given(userService.update(any())).willReturn(new CustomResponse("Пользователь обновлён", 200));

        mockMvc.perform(put("/users")
                        .content(userJson("new@example.com", "jules", "Джулс Уиннфилд", "1962-01-01", 1L))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("PUT /user без id возвращает 400")
    public void updateWithoutId() throws Exception {
        mockMvc.perform(put("/users")
                        .content(userJson("new@example.com", "jules", null, null, null))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.id", hasSize(1)));
    }

    @Test
    @DisplayName("PUT /user с невалидным email возвращает 400")
    public void updateInvalidEmail() throws Exception {
        mockMvc.perform(put("/users")
                        .content(userJson("нет-собаки", "jules", null, "1962-01-01", 1L))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error.email", hasSize(1)));
    }

    @Test
    @DisplayName("GET /user возвращает 200")
    public void getAllUser() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk());
    }

    private String userJson(String email, String login, String name, String birthday, Long id) {
        StringBuilder sb = new StringBuilder("{");
        if (id != null) {
            sb.append("\"id\":").append(id).append(",");
        }
        sb.append("\"email\":\"").append(email).append("\",");
        sb.append("\"login\":\"").append(login).append("\"");
        if (name != null) {
            sb.append(",\"name\":\"").append(name).append("\"");
        }
        if (birthday != null) {
            sb.append(",\"birthday\":\"").append(birthday).append("\"");
        }
        return sb.append("}").toString();
    }
}
