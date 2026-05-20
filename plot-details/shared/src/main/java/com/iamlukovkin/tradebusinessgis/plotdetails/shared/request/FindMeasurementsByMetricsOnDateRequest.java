package com.iamlukovkin.tradebusinessgis.plotdetails.shared.request;

import java.time.LocalDate;
import java.util.Set;

public record FindMeasurementsByMetricsOnDateRequest(Set<Long> metricIds, Set<Long> plotIds, LocalDate date) {
}
