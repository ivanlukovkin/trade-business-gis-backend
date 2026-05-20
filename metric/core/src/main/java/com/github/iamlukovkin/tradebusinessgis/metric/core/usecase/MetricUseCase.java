package com.github.iamlukovkin.tradebusinessgis.metric.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.exception.MetricNotFoundException;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.MetricRepositorySpi;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class MetricUseCase implements MetricServiceApi {

    private final MetricRepositorySpi repository;

    @Override
    public Metric findById(Long id) throws MetricNotFoundException {
        return repository.findMetricById(id);
    }

    @Override
    public List<Metric> findMetricsByCategory(Long categoryId) {
        return repository.findMetricsByCategoryId(categoryId);
    }
}
