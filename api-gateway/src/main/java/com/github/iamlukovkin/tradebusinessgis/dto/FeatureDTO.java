package com.github.iamlukovkin.tradebusinessgis.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Информация о характеристике гео-объекта")
public record FeatureDTO(

        @Schema(
                description = "Уникальный идентификатор характеристики",
                example = "34",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @JsonProperty("id")
        Long id,

        @Schema(
                description = "Полное название характеристики (оригинальное)",
                example = "Температура поверхности",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @JsonProperty("full_name")
        String fullName,

        @Schema(
                description = "Локализованное название характеристики",
                example = "Температура",
                nullable = true)
        @JsonProperty("located_name")
        String locatedName
) {
    public FeatureDTO {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be empty");
        }
    }
}