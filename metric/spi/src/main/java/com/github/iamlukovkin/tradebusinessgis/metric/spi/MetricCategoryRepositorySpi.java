package com.github.iamlukovkin.tradebusinessgis.metric.spi;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;

import java.util.List;

public interface MetricCategoryRepositorySpi {
    List<MetricCategory> findCategoriesByProductId(Long productId);
}
