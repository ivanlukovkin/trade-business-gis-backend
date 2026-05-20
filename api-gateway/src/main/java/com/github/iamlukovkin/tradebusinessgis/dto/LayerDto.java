package com.github.iamlukovkin.tradebusinessgis.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Слой данных")
public class LayerDto {

    @JsonProperty("id")
    @Schema(description = "Уникальный идентификатор слоя", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @JsonProperty("region_id")
    @Schema(description = "ID региона, к которому относится слой", example = "-1")
    private Long regionId;

    @JsonProperty("full_name")
    @Schema(description = "Название слоя", example = "Температура поверхности")
    private String fullName;

    @JsonProperty("features")
    @Schema(description = "Характеристики, доступные в слое")
    private List<FeatureDTO> features;
}