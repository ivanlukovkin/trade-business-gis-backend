package com.github.iamlukovkin.tradebusinessgis.metric.api.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.FindMetricRequest;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.FindMetricsByCategoryRequest;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricResponse;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class MetricGrpcService extends MetricServiceGrpc.MetricServiceImplBase {
    private final MetricServiceApi serviceApi;

    private @NonNull MetricResponse getMetricResponse(Metric found) {
        return MetricResponse.newBuilder()
                .setId(found.id())
                .setAggregationType(found.aggregationType())
                .setCode(found.code())
                .putAllLocatedNames(found.locatedNames())
                .build();
    }

    @Override
    public void findById(FindMetricRequest request, StreamObserver<MetricResponse> responseObserver) {
        Metric found = serviceApi.findById(request.getId());
        responseObserver.onNext(getMetricResponse(found));
        responseObserver.onCompleted();
    }

    @Override
    public void findByCategory(FindMetricsByCategoryRequest request, StreamObserver<MetricResponse> responseObserver) {
        serviceApi.findMetricsByCategory(request.getCategoryId())
                .stream()
                .map(this::getMetricResponse)
                .forEach(responseObserver::onNext);
        responseObserver.onCompleted();
    }
}
