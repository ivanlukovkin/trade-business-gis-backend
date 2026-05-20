package com.github.iamlukovkin.tradebusinessgis.metric.shared.domain;

import lombok.Builder;

import java.util.Map;

@Builder
public record MetricCategory(Long id, Map<String, String> locatedNames, Long parentId) {
}
