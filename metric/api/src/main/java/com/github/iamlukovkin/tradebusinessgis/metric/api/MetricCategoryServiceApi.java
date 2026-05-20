package com.github.iamlukovkin.tradebusinessgis.metric.api;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;

import java.util.List;

public interface MetricCategoryServiceApi {
    List<MetricCategory> getCategoriesOfProduct(Long productId);
}
