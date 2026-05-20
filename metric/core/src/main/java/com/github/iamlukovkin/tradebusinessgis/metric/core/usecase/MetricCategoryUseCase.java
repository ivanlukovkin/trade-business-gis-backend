package com.github.iamlukovkin.tradebusinessgis.metric.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricCategoryServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.MetricCategoryRepositorySpi;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class MetricCategoryUseCase implements MetricCategoryServiceApi {

    private final MetricCategoryRepositorySpi repository;

    @Override
    public List<MetricCategory> getCategoriesOfProduct(Long productId) {
        return repository.findCategoriesByProductId(productId);
    }
}
