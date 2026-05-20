package com.iamlukovkin.tradebusinessgis.plotdetails.api;

import com.iamlukovkin.tradebusinessgis.plotdetails.shared.request.*;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.AvailableDatesResponse;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.MeasurementsByMetricsResponse;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.PlotDetailsOfMetricOnDateResponse;

public interface PlotDetailsService {
    PlotDetailsOfMetricOnDateResponse findPlotDetailsOfMetricOnDate(
            FindPlotDetailsOfMetricsOnDateRequest request);

    PlotDetailsOfMetricOnDateResponse findMeasurementDifferenceBetweenDates(
            FindMeasurementDifferenceBetweenDatesRequest request);

    MeasurementsByMetricsResponse findSummarizedMeasurementsByMetricsOnDate(
            FindMeasurementsByMetricsOnDateRequest request);

    MeasurementsByMetricsResponse findAveragedMeasurementsByMetricsOnDate(
            FindMeasurementsByMetricsOnDateRequest request);

    MeasurementsByMetricsResponse findMeasurementsByMetricsOnDateByPercentile(
            FindMeasurementsByMetricsOnDateRequest request);

    AvailableDatesResponse findAvailableDatesForMetricsAndPlots(
            FindAvailableDatesForMetricsAndPlotsRequest request);

    AvailableDatesResponse findAvailableDatesForMetricAndPlots(
            FindAvailableDatesForMetricAndPlotsRequest request);
}
