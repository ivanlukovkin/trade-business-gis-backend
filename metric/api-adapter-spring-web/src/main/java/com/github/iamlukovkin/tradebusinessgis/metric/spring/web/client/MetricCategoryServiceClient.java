package com.github.iamlukovkin.tradebusinessgis.metric.spring.web.client;

import com.github.iamlukovkin.tradebusinessgis.metric.api.MetricCategoryServiceApi;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.FindCategoriesByProductRequest;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricCategoryServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class MetricCategoryServiceClient implements MetricCategoryServiceApi {

    private final MetricCategoryServiceGrpc.MetricCategoryServiceBlockingStub stub;

    @Override
    public List<MetricCategory> getCategoriesOfProduct(Long productId) {
        return StreamSupport.stream(
                Spliterators.spliteratorUnknownSize(
                        stub.getCategoriesOfProduct(FindCategoriesByProductRequest.newBuilder()
                                .setProductId(productId)
                                .build()),
                        Spliterator.DISTINCT),
                false)
                .map(metricCategoryResponse -> MetricCategory.builder()
                        .id(metricCategoryResponse.getId())
                        .parentId(metricCategoryResponse.getParentId())
                        .locatedNames(metricCategoryResponse.getLocatedNamesMap())
                        .build())
                .toList();
    }
}
