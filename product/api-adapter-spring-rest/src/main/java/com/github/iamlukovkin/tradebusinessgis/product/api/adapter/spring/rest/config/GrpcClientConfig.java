package com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.rest.config;

import com.github.iamlukovkin.tradebusinessgis.product.grpc.ProductCategoryServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcClientConfig {

    @Bean
    public ProductServiceGrpc.ProductServiceBlockingStub productServiceBlockingStub(
            @Value("${spring.grpc.client.product-service.address}") String address) {
        return ProductServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    @Bean
    public ProductCategoryServiceGrpc.ProductCategoryServiceBlockingStub productCategoryServiceBlockingStub(
            @Value("${spring.grpc.client.product-service.address}") String address) {
        return ProductCategoryServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    private static ManagedChannel getManagedChannel(String address) {
        return ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build();
    }
}