package com.iamlukovkin.tradebusinessgis.plotdetails.shared.request;

import java.time.LocalDate;
import java.util.Set;

public record FindMeasurementDifferenceBetweenDatesRequest(Long metricId, Set<Long> plotIds,
                                                           LocalDate before, LocalDate after) {
}
