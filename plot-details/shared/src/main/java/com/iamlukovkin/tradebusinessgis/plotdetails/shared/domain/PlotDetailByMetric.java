package com.iamlukovkin.tradebusinessgis.plotdetails.shared.domain;

import java.time.OffsetDateTime;

public record PlotDetailByMetric(Long metricId, Long plotId, Double measurement, OffsetDateTime dateOf) {
}
