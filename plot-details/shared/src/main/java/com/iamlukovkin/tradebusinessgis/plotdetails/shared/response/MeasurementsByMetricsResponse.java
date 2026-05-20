package com.iamlukovkin.tradebusinessgis.plotdetails.shared.response;

import java.util.Map;

public record MeasurementsByMetricsResponse(Map<Long, Double> metricToMeasurementMap) {
}
