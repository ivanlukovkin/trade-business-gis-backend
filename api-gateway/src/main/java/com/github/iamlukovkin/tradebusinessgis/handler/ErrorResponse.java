package com.github.iamlukovkin.tradebusinessgis.handler;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
@Schema(description = "Ответ, содержащий информацию об ошибке")
public final class ErrorResponse {
    @Schema(description = "HTTP-статус")
    private final int status;
    @Schema(description = "Сообщение об ошибке")
    private final String message;
    @Schema(description = "Выброшенное исключение")
    private final String exception;
    @Schema(description = "Причина ошибки")
    private final String cause;
    @Schema(description = "Время возниковновения ошибки")
    private final LocalDateTime timestamp = LocalDateTime.now();

    @Override
    public String toString() {
        return "{" +
                "\"status\":\"" + status + '\"' +
                "\"message\":\"" + message + '\"' +
                "\"exception\":\"" + exception + '\"' +
                "\"cause\":\"" + cause + '\"' +
                "\"timestamp\":\"" + timestamp + '\"' +
                '}';
    }
}
