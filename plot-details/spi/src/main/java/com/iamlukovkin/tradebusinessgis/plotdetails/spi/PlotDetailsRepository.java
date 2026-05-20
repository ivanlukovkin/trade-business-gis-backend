package com.iamlukovkin.tradebusinessgis.plotdetails.spi;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public interface PlotDetailsRepository {
    Map<Long, Double> findDetailsOfMetricOnDate(Long metricId, Set<Long> plotIds, LocalDate dateOf);

    Map<Long, Double> findDifferenceOfMetricByPlotsBetweenDates(Long metricId, Set<Long> plotIds,
                                                                LocalDate before, LocalDate after);

    Map<Long, Double> findMeasurementsByMetricsOnDate(Long plotId, LocalDate date);

    Set<LocalDate> findDatesOfMetricsAndPlots(Set<Long> metricIds, Set<Long> plotIds);

    Set<LocalDate> findDatesOfMetricAndPlots(Long metricId, Set<Long> plotIds);

    Map<Long, Double> findSummarizedByMetricsOfPlots(Set<Long> plotIds, Set<Long> metricIds, LocalDate dateOf);

    Map<Long, Double> findAveragedByMetricsOfPlots(Set<Long> plotIds, Set<Long> metricIds, LocalDate dateOf);

    Map<Long, Double> findMeasurementsOfSelectedPlotsByPercentiles(Set<Long> plotIds,
                                                                   Set<Long> metricIds,
                                                                   LocalDate dateOf);
}
