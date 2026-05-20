package com.github.iamlukovkin.tradebusinessgis.metric.api;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;

import java.util.List;

public interface MetricServiceApi {
    Metric findById(Long id);
    List<Metric> findMetricsByCategory(Long categoryId);
}
