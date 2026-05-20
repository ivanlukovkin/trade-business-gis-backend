package com.github.iamlukovkin.tradebusinessgis.model;

import lombok.*;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryModel {
    private Long id;
    @ToString.Exclude
    private ProductCategoryModel parent;

    @Builder.Default
    @ToString.Exclude
    private Map<String, String> locatedNames = new HashMap<>();
}
