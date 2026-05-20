package com.github.iamlukovkin.tradebusinessgis.metric.shared.exception;

public class MetricNotFoundException extends RuntimeException {
    public MetricNotFoundException(Long id) {
        super("Metric with id=%d not found".formatted(id));
    }
}
