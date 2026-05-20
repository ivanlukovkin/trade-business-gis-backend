package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;

import java.time.OffsetDateTime;

public interface MapDetailByMetric extends Auditable {
    Double getMeasurement();
    Metric getMetric();
    Plot getPlot();
    OffsetDateTime getRegisteredAt();
}
