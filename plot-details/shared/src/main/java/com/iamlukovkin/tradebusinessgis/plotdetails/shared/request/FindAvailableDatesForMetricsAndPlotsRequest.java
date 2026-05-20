package com.iamlukovkin.tradebusinessgis.plotdetails.shared.request;

import java.util.Set;

public record FindAvailableDatesForMetricsAndPlotsRequest(Set<Long> metricIds, Set<Long> plotIds) {
}
