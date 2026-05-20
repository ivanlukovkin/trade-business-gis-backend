package com.github.iamlukovkin.tradebusinessgis.product.shared;

import lombok.Builder;

import java.util.Map;

@Builder
public record ProductCategory(
        Long id,

        Map<String, String> locatedNames,

        Long parentId
) {}