package com.github.iamlukovkin.tradebusinessgis.metric.spring.web.controller;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricCategoryServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("metric-categories")
public class MetricCategoriesRestController {
    private final MetricCategoryServiceApi serviceApi;

    @GetMapping("of-product/{id}")
    public ResponseEntity<List<MetricCategory>> getCategoriesOfProduct(@PathVariable("id") Long productId) {
        return ResponseEntity.ok(serviceApi.getCategoriesOfProduct(productId));
    }
}
