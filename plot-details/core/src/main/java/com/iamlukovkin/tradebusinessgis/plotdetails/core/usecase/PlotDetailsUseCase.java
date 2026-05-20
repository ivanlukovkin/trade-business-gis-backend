package com.iamlukovkin.tradebusinessgis.plotdetails.core.usecase;

import com.iamlukovkin.tradebusinessgis.plotdetails.api.PlotDetailsService;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.request.*;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.AvailableDatesResponse;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.MeasurementsByMetricsResponse;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.PlotDetailsOfMetricOnDateResponse;
import com.iamlukovkin.tradebusinessgis.plotdetails.spi.PlotDetailsRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PlotDetailsUseCase implements PlotDetailsService {
    private final PlotDetailsRepository repository;

    @Override
    public PlotDetailsOfMetricOnDateResponse findPlotDetailsOfMetricOnDate(
            FindPlotDetailsOfMetricsOnDateRequest request) {
        return new PlotDetailsOfMetricOnDateResponse(
                repository.findDetailsOfMetricOnDate(request.metricId(), request.plotIds(), request.dateOf()));
    }

    @Override
    public PlotDetailsOfMetricOnDateResponse findMeasurementDifferenceBetweenDates(
            FindMeasurementDifferenceBetweenDatesRequest request) {
        return new PlotDetailsOfMetricOnDateResponse(
                repository.findDifferenceOfMetricByPlotsBetweenDates(request.metricId(), request.plotIds(),
                        request.before(), request.after()));
    }

    @Override
    public MeasurementsByMetricsResponse findSummarizedMeasurementsByMetricsOnDate(
            FindMeasurementsByMetricsOnDateRequest request) {
        return new MeasurementsByMetricsResponse(
                repository.findSummarizedByMetricsOfPlots(request.plotIds(), request.metricIds(), request.date()));
    }

    @Override
    public MeasurementsByMetricsResponse findAveragedMeasurementsByMetricsOnDate(
            FindMeasurementsByMetricsOnDateRequest request) {
        return new MeasurementsByMetricsResponse(
                repository.findAveragedByMetricsOfPlots(request.plotIds(), request.metricIds(), request.date()));
    }

    @Override
    public MeasurementsByMetricsResponse findMeasurementsByMetricsOnDateByPercentile(
            FindMeasurementsByMetricsOnDateRequest request) {
        return new MeasurementsByMetricsResponse(
                repository.findMeasurementsOfSelectedPlotsByPercentiles(request.plotIds(), request.metricIds(),
                        request.date()));
    }

    @Override
    public AvailableDatesResponse findAvailableDatesForMetricsAndPlots(
            FindAvailableDatesForMetricsAndPlotsRequest request) {
        return new AvailableDatesResponse(
                repository.findDatesOfMetricsAndPlots(request.metricIds(), request.plotIds()));
    }

    @Override
    public AvailableDatesResponse findAvailableDatesForMetricAndPlots(
            FindAvailableDatesForMetricAndPlotsRequest request) {
        return new AvailableDatesResponse(
                repository.findDatesOfMetricAndPlots(request.metricId(), request.plotIds()));
    }
}
