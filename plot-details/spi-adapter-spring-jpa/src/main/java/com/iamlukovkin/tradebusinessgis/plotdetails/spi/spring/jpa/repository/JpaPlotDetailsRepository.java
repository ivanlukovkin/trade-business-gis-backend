package com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.repository;

import com.iamlukovkin.tradebusinessgis.plotdetails.spi.PlotDetailsRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@RequiredArgsConstructor
public class JpaPlotDetailsRepository implements PlotDetailsRepository {

    private final PlotDetailRepository repository;

    @Override
    public Map<Long, Double> findDetailsOfMetricOnDate(Long metricId, Set<Long> plotIds, LocalDate dateOf) {
        Map<Long, Double> response = new HashMap<>();
        repository.findMeasurementsOfPlotsOnDateByMetric(metricId, plotIds.stream().toList(), dateOf)
                .forEach(queryResponse ->
                        response.put(queryResponse.getPlotId(), queryResponse.getMeasurement()));
        return response;
    }

    @Override
    public Map<Long, Double> findDifferenceOfMetricByPlotsBetweenDates(Long metricId, Set<Long> plotIds,
                                                                       LocalDate before, LocalDate after) {
        Map<Long, Double> response = new HashMap<>();
        repository.findDifferenceBetweenDatesOfMetric(plotIds.stream().toList(), metricId, before, after)
                .forEach(queryResponse ->
                        response.put(queryResponse.getPlotId(), queryResponse.getMeasurement()));
        return response;
    }

    @Override
    public Map<Long, Double> findMeasurementsByMetricsOnDate(Long plotId, LocalDate date) {
        Map<Long, Double> response = new HashMap<>();
        repository.findMeasurementsOfPlotOnDate(plotId, date).forEach(queryResponse ->
                response.put(queryResponse.getMetricId(), queryResponse.getMeasurement()));
        return response;
    }

    @Override
    public Set<LocalDate> findDatesOfMetricsAndPlots(Set<Long> metricIds, Set<Long> plotIds) {
        return new HashSet<>(repository.findDatesOfMetricsAndPlots(metricIds.stream().toList(),
                plotIds.stream().toList()));
    }

    @Override
    public Set<LocalDate> findDatesOfMetricAndPlots(Long metricId, Set<Long> plotIds) {
        return findDatesOfMetricsAndPlots(Set.of(metricId), plotIds);
    }

    @Override
    public Map<Long, Double> findSummarizedByMetricsOfPlots(Set<Long> plotIds, Set<Long> metricIds, LocalDate dateOf) {
        Map<Long, Double> response = new HashMap<>();
        repository.findSummarizedByMetricsOfPlots(
                        plotIds.stream().toList(),
                        metricIds.stream().toList(),
                        dateOf)
                .forEach(queryResponse -> response.put(queryResponse.getMetricId(),
                        queryResponse.getMeasurement()));
        return response;
    }

    @Override
    public Map<Long, Double> findAveragedByMetricsOfPlots(Set<Long> plotIds, Set<Long> metricIds, LocalDate dateOf) {
        Map<Long, Double> response = new HashMap<>();
        repository.findAveragedByMetricsOfPlots(
                        plotIds.stream().toList(),
                        metricIds.stream().toList(),
                        dateOf)
                .forEach(queryResponse -> response.put(queryResponse.getMetricId(),
                        queryResponse.getMeasurement()));
        return response;
    }

    @Override
    public Map<Long, Double> findMeasurementsOfSelectedPlotsByPercentiles(Set<Long> plotIds,
                                                                          Set<Long> metricIds,
                                                                          LocalDate dateOf) {
        Map<Long, Double> response = new HashMap<>();
        repository.findMeasurementsOfSelectedPlotsByPercentiles(plotIds.stream().toList(), metricIds.stream().toList(),
                        dateOf)
                .forEach(queryResponse -> response.put(queryResponse.getMetricId(),
                        queryResponse.getMeasurement()));
        return response;
    }
}
