package com.iamlukovkin.tradebusinessgis.plotdetails.shared.response;

import java.util.Map;

public record PlotDetailsOfMetricOnDateResponse(Map<Long, Double> plotToMeasurementMap) {
}
