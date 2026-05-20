package com.github.iamlukovkin.tradebusinessgis.metric.spring.web.client;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.FindMetricRequest;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.FindMetricsByCategoryRequest;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricResponse;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class MetricServiceClient implements MetricServiceApi {

    private final MetricServiceGrpc.MetricServiceBlockingStub stub;

    private Metric getMetric(MetricResponse response) {
        return Metric.builder()
                .id(response.getId())
                .locatedNames(response.getLocatedNamesMap())
                .aggregationType(response.getAggregationType())
                .code(response.getCode())
                .build();
    }

    @Override
    public Metric findById(Long id) {
        return getMetric(stub.findById(FindMetricRequest.newBuilder().setId(id).build()));
    }

    @Override
    public List<Metric> findMetricsByCategory(Long categoryId) {
        return StreamSupport.stream(
                        Spliterators.spliteratorUnknownSize(stub.findByCategory(
                                        FindMetricsByCategoryRequest.newBuilder().setCategoryId(categoryId).build()),
                                Spliterator.DISTINCT),
                        false)
                .map(this::getMetric)
                .toList();
    }
}
