package com.github.iamlukovkin.tradebusinessgis.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class UserWebResponse {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("email")
    @Email(message = "Некорректный формат email")
    private String email;

    @JsonProperty("username")
    @Size(min = 5, max = 50, message = "Имя пользователя должно содержать от 5 до 50 символов")
    private String username;

    @JsonProperty("full_name")
    @Size(max = 120, message = "Полное имя пользователя должно быть не больше 120 символов")
    private String fullName;

    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    @JsonProperty("role")
    private String role;
}