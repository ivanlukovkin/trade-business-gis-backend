package com.github.iamlukovkin.tradebusinessgis.product.shared;

import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record Product(
        Long id,

        @NotNull(message = "Located names are required")
        Map<String, String> locatedNames,

        Map<String, String> descriptions,

        Long categoryId,

        Boolean isPredefined
) {
}

