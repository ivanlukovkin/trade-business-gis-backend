package com.iamlukovkin.tradebusinessgis.plotdetails.shared.request;

import java.util.Set;

public record FindAvailableDatesForMetricAndPlotsRequest(Long metricId, Set<Long> plotIds) {
}
