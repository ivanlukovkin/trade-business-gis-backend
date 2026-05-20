package com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.MetricRepositorySpi;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.entity.MetricEntity;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.repository.MetricRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class JpaMetricRepository implements MetricRepositorySpi {

    private final MetricRepository repository;

    private static @NonNull Function<MetricEntity, Metric> getMetricMapper() {
        return metricEntity -> Metric.builder()
                .id(metricEntity.getId())
                .code(metricEntity.getCode())
                .aggregationType(metricEntity.getAggregationType())
                .locatedNames(metricEntity.getLocatedNames())
                .build();
    }

    @Override
    public Metric findMetricById(Long id) {
        return repository.findById(id)
                .map(getMetricMapper())
                .orElseThrow();
    }

    @Override
    public List<Metric> findMetricsByCategoryId(Long id) {
        return repository.findMetricsByCategoryId(id)
                .stream()
                .map(getMetricMapper())
                .toList();
    }
}
