package com.github.iamlukovkin.tradebusinessgis.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import com.github.iamlukovkin.tradebusinessgis.groups.SignUpRequestCheckGroup;

@Data
@Schema(description = "Запрос на регистрацию")
public class UserWebRequest {

    @Size(min = 5, max = 50, message = "Имя пользователя должно содержать от 5 до 50 символов", groups = SignUpRequestCheckGroup.class)
    @NotBlank(message = "Имя пользователя не может быть пустыми", groups = SignUpRequestCheckGroup.class)
    private String username;

    @Size(min = 5, max = 255, message = "Адрес электронной почты должен содержать от 5 до 255 символов", groups = SignUpRequestCheckGroup.class)
    @NotBlank(message = "Адрес электронной почты не может быть null или пустыми", groups = SignUpRequestCheckGroup.class)
    @Pattern(regexp = "^[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$", message = "Email адрес должен быть в формате user@example.com", groups = SignUpRequestCheckGroup.class)
    private String email;

    @Size(max = 120, message = "ФИО пользователя должно быть не больше 120 символов", groups = SignUpRequestCheckGroup.class)
    @NotBlank(message = "ФИО не может быть null или пустым", groups = SignUpRequestCheckGroup.class)
    private String fullName;

    @Size(min = 8, max = 255, message = "Длина пароля должна быть от 8 до 255 символов", groups = SignUpRequestCheckGroup.class)
    @Size(max = 255, message = "Длина пароля должна быть не более 255 символов", groups = SignUpRequestCheckGroup.class)
    private String password;

}