package com.github.iamlukovkin.tradebusinessgis.metric.spi;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.exception.MetricNotFoundException;

import java.util.List;

public interface MetricRepositorySpi {
    Metric findMetricById(Long id) throws MetricNotFoundException;

    List<Metric> findMetricsByCategoryId(Long id);
}
