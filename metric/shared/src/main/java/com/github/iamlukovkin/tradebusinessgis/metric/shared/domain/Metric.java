package com.github.iamlukovkin.tradebusinessgis.metric.shared.domain;

import lombok.Builder;

import java.util.Map;

@Builder
public record Metric(Long id, String aggregationType, String code, Map<String, String> locatedNames) {
}
