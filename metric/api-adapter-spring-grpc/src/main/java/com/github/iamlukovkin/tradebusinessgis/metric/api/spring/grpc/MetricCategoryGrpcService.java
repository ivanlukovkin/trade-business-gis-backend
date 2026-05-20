package com.github.iamlukovkin.tradebusinessgis.metric.api.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricCategoryServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.FindCategoriesByProductRequest;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricCategoryResponse;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricCategoryServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class MetricCategoryGrpcService extends MetricCategoryServiceGrpc.MetricCategoryServiceImplBase {
    private final MetricCategoryServiceApi serviceApi;

    @Override
    public void getCategoriesOfProduct(FindCategoriesByProductRequest request,
                                       StreamObserver<MetricCategoryResponse> responseObserver) {
        serviceApi.getCategoriesOfProduct(request.getProductId())
                .stream()
                .map(metricCategory -> {
                    MetricCategoryResponse.Builder builder = getBuilder(metricCategory);
                    if (metricCategory.parentId() != null) builder.setParentId(metricCategory.parentId());
                    return builder.build();
                })
                .forEach(responseObserver::onNext);
        responseObserver.onCompleted();
    }

    private static MetricCategoryResponse.@NonNull Builder getBuilder(MetricCategory metricCategory) {
        return MetricCategoryResponse.newBuilder()
                .setId(metricCategory.id())
                .putAllLocatedNames(metricCategory.locatedNames());
    }
}
