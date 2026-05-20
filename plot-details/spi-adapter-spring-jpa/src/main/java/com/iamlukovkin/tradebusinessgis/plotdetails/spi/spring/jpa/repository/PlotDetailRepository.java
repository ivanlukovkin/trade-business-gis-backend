package com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.repository;

import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.entity.PlotDetailEntity;
import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.entity.id.PlotDetailEntityKey;
import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.query.MeasurementOfPlotOnDateResponse;
import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.query.MeasurementOfPlotResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PlotDetailRepository extends JpaRepository<PlotDetailEntity, PlotDetailEntityKey> {

    @Query(value = """
            SELECT before.plot_id AS plot_id,
                CASE
                    WHEN before.measurement IS NULL THEN COALESCE(after.measurement, 0)
                    ELSE COALESCE(after.measurement, 0) - COALESCE(before.measurement, 0)
                END AS measurement
            FROM (
                SELECT DISTINCT pd.measurement, pd.plot_id
                FROM plot_detail pd
                WHERE pd.plot_id IN (:plotIds)
                    AND pd.metric_id = :metricId
                    AND DATE(pd.date_of) = :before
            ) AS before
            JOIN (
                SELECT DISTINCT pd.measurement, pd.plot_id
                FROM plot_detail pd
                WHERE pd.plot_id IN (:plotIds)
                    AND pd.metric_id = :metricId
                    AND DATE(pd.date_of) = :after
            ) AS after ON before.plot_id = after.plot_id""",
            nativeQuery = true)
    List<MeasurementOfPlotOnDateResponse> findDifferenceBetweenDatesOfMetric(
            @Param("plotIds") List<Long> plotIds,
            @Param("metricId") Long metricId,
            @Param("before") LocalDate before,
            @Param("after") LocalDate after);

    @Query(value = """
            SELECT DISTINCT pd.measurement, pd.plot_id
            FROM plot_detail pd
            WHERE pd.metric_id = :metricId
                AND pd.plot_id IN (:plotIds)
                AND pd.date_of >= DATE_TRUNC('month', CAST(:date AS timestamp))
                AND pd.date_of < DATE_TRUNC('month', CAST(:date AS timestamp)) + INTERVAL '1 month'""",
            nativeQuery = true)
    List<MeasurementOfPlotOnDateResponse> findMeasurementsOfPlotsOnDateByMetric(
            @Param("metricId") Long metricId,
            @Param("plotIds") List<Long> plotIds,
            @Param("date") LocalDate date);

    @Query(value = """
            SELECT DISTINCT pd.metric_id, MAX(pd.measurement) AS measurement
            FROM plot_detail pd
            WHERE pd.plot_id = :plotId AND DATE(pd.date_of) = :dateOf
            GROUP BY pd.metric_id""",
            nativeQuery = true)
    List<MeasurementOfPlotResponse> findMeasurementsOfPlotOnDate(@Param("plotId") Long plotId,
                                                                 @Param("dateOf") LocalDate dateOf);

    @Query(value = """
            SELECT
                pd.metric_id,
                PERCENTILE_CONT(0.5) WITHIN GROUP (ORDER BY pd.measurement)
            FROM plot_detail pd
            WHERE pd.plot_id IN (:plotIds)
                AND pd.metric_id IN (:metricIds)
                AND pd.registered_at >= DATE_TRUNC('month', CAST(:dateOf AS timestamp))
                AND pd.registered_at < DATE_TRUNC('month', CAST(:dateOf AS timestamp)) + INTERVAL '1 month'
            GROUP BY pd.metric_id""",
            nativeQuery = true)
    List<MeasurementOfPlotResponse> findMeasurementsOfSelectedPlotsByPercentiles(
            @Param("plotIds") List<Long> plotIds,
            @Param("metricIds") List<Long> metricIds,
            @Param("dateOf") LocalDate dateOf);

    @Query(value = """
            SELECT
                pd.metric_id,
                SUM(pd.measurement) measurement
            FROM plot_detail pd
            WHERE pd.plot_id IN (:plotIds)
                AND pd.metric_id IN (:metricIds)
                AND pd.registered_at >= DATE_TRUNC('month', CAST(:dateOf AS timestamp))
                AND pd.registered_at < DATE_TRUNC('month', CAST(:dateOf AS timestamp)) + INTERVAL '1 month'
            GROUP BY pd.metric_id
            """, nativeQuery = true)
    List<MeasurementOfPlotResponse> findSummarizedByMetricsOfPlots(
            @Param("plotIds") List<Long> plotIds,
            @Param("metricIds") List<Long> metricIds,
            @Param("dateOf") LocalDate dateOf);

    @Query(value = """
            SELECT
                pd.metric_id,
                AVG(pd.measurement) measurement
            FROM plot_detail pd
            WHERE pd.plot_id IN (:plotIds)
                AND pd.metric_id IN (:metricIds)
                AND pd.registered_at >= DATE_TRUNC('month', CAST(:dateOf AS timestamp))
                AND pd.registered_at < DATE_TRUNC('month', CAST(:dateOf AS timestamp)) + INTERVAL '1 month'
            GROUP BY pd.metric_id
            """, nativeQuery = true)
    List<MeasurementOfPlotResponse> findAveragedByMetricsOfPlots(
            @Param("plotIds") List<Long> plotIds,
            @Param("metricIds") List<Long> metricIds,
            @Param("dateOf") LocalDate dateOf);

    @Query(value = """
            SELECT DISTINCT DATE(pd.date_of)
            FROM plot_detail pd
            WHERE pd.plot_id IN (:plotIds) AND pd.metric_id IN (:metricIds)
            ORDER BY DATE(pd.date_of)""",
            nativeQuery = true)
    List<LocalDate> findDatesOfMetricsAndPlots(@Param("metricIds") List<Long> metricIds,
                                       @Param("plotIds") List<Long> plotIds);
}
