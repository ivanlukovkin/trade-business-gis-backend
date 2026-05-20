package com.iamlukovkin.tradebusinessgis.plotdetails.api.spring.grpc;

import com.iamlukovkin.tradebusinessgis.plotdetails.api.PlotDetailsService;
import com.iamlukovkin.tradebusinessgis.plotdetails.grpc.*;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.request.*;
import com.iamlukovkin.tradebusinessgis.plotdetails.shared.response.PlotDetailsOfMetricOnDateResponse;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.service.GrpcService;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.stream.Collectors;

@Slf4j
@GrpcService
@RequiredArgsConstructor
public class PlotDetailGrpcService extends PlotDetailServiceGrpc.PlotDetailServiceImplBase {

    private final PlotDetailsService detailsService;

    @Override
    public void getPlotMeasurements(GetPlotDetailsRequest request,
                                    StreamObserver<PlotDetailsResponse> responseObserver) {
        FindPlotDetailsOfMetricsOnDateRequest domainRequest = new FindPlotDetailsOfMetricsOnDateRequest(
                request.getMetricId(),
                new HashSet<>(request.getPlotIdsList()),
                toLocalDate(request.getTargetDate())
        );
        PlotDetailsOfMetricOnDateResponse domainResponse = detailsService.findPlotDetailsOfMetricOnDate(domainRequest);
        PlotDetailsResponse grpcResponse = PlotDetailsResponse.newBuilder()
                .putAllMeasurementByPlot(domainResponse.plotToMeasurementMap())
                .build();
        responseObserver.onNext(grpcResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void getMeasurementDiff(GetMeasurementDifferenceRequest request,
                                   StreamObserver<PlotDetailsResponse> responseObserver) {
        responseObserver.onNext(PlotDetailsResponse.newBuilder()
                .putAllMeasurementByPlot(detailsService.findMeasurementDifferenceBetweenDates(
                                new FindMeasurementDifferenceBetweenDatesRequest(
                                        request.getMetricId(),
                                        new HashSet<>(request.getPlotIdsList()),
                                        toLocalDate(request.getStartDate()),
                                        toLocalDate(request.getEndDate())))
                        .plotToMeasurementMap())
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getSummarizedMeasurements(
            GetMeasurementsRequest request,
            StreamObserver<MeasurementsResponse> responseObserver) {
        responseObserver.onNext(MeasurementsResponse.newBuilder()
                .putAllMeasurementByMetric(detailsService.findSummarizedMeasurementsByMetricsOnDate(
                                new FindMeasurementsByMetricsOnDateRequest(
                                        new HashSet<>(request.getMetricIdsList()),
                                        new HashSet<>(request.getPlotIdsList()),
                                        toLocalDate(request.getReferenceDate())))
                        .metricToMeasurementMap())
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getAveragedMeasurements(GetMeasurementsRequest request,
                                        StreamObserver<MeasurementsResponse> responseObserver) {
        responseObserver.onNext(MeasurementsResponse.newBuilder()
                .putAllMeasurementByMetric(detailsService.findAveragedMeasurementsByMetricsOnDate(
                                new FindMeasurementsByMetricsOnDateRequest(
                                        new HashSet<>(request.getMetricIdsList()),
                                        new HashSet<>(request.getPlotIdsList()),
                                        toLocalDate(request.getReferenceDate())))
                        .metricToMeasurementMap())
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getPercentileMeasurements(GetMeasurementsRequest request,
                                          StreamObserver<MeasurementsResponse> responseObserver) {
        responseObserver.onNext(MeasurementsResponse.newBuilder()
                .putAllMeasurementByMetric(detailsService.findMeasurementsByMetricsOnDateByPercentile(
                                new FindMeasurementsByMetricsOnDateRequest(
                                        new HashSet<>(request.getMetricIdsList()),
                                        new HashSet<>(request.getPlotIdsList()),
                                        toLocalDate(request.getReferenceDate())))
                        .metricToMeasurementMap())
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getAvailableDatesForMetrics(
            GetAvailableDatesRequest request,
            StreamObserver<DatesResponse> responseObserver) {
        responseObserver.onNext(DatesResponse.newBuilder()
                .addAllAvailableDates(detailsService.findAvailableDatesForMetricsAndPlots(
                                new FindAvailableDatesForMetricsAndPlotsRequest(
                                        new HashSet<>(request.getMetricIdsList()),
                                        new HashSet<>(request.getPlotIdsList())))
                        .dates()
                        .stream()
                        .map(this::toProtoTimestamp)
                        .collect(Collectors.toList()))
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getAvailableDatesForMetric(
            GetAvailableDatesRequest request,
            StreamObserver<DatesResponse> responseObserver) {
        responseObserver.onNext(DatesResponse.newBuilder()
                .addAllAvailableDates(detailsService.findAvailableDatesForMetricAndPlots(
                                new FindAvailableDatesForMetricAndPlotsRequest(
                                        request.getSingleMetricId(),
                                        new HashSet<>(request.getPlotIdsList())))
                        .dates()
                        .stream()
                        .map(this::toProtoTimestamp)
                        .collect(Collectors.toList()))
                .build());
        responseObserver.onCompleted();
    }

    private LocalDate toLocalDate(com.google.protobuf.Timestamp timestamp) {
        if (timestamp == null) return null;
        return Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos())
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }

    private com.google.protobuf.Timestamp toProtoTimestamp(LocalDate date) {
        if (date == null) return null;
        Instant instant = date.atStartOfDay(ZoneId.systemDefault()).toInstant();
        return com.google.protobuf.Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}