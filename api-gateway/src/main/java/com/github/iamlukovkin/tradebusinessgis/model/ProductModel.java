package com.github.iamlukovkin.tradebusinessgis.model;

import lombok.*;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductModel {

    private Long id;

    @ToString.Exclude
    @Builder.Default
    private Map<String, String> locatedNames = new HashMap<>();

    @ToString.Exclude
    @Builder.Default
    private Map<String, String> descriptions = new HashMap<>();

    @ToString.Exclude
    private ProductCategoryModel category;

    private Boolean isPredefined;
}
