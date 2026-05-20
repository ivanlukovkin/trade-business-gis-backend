package com.github.iamlukovkin.tradebusinessgis.config;

import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.PlotServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.metric.api.grpc.MetricCategoryServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.lkvkn.tradegis.proto.product.ProductServiceGrpc;
import org.lkvkn.tradegis.proto.user.UserServiceGrpc;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcConfig {

    @Bean
    public UserServiceGrpc.UserServiceBlockingStub userServiceBlockingStub(
            @Value("${spring.grpc.client.user-channel.address}") String address) {
        return UserServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    @Bean
    public ProductServiceGrpc.ProductServiceBlockingStub productServiceBlockingStub(
            @Value("${spring.grpc.client.product-channel.address}") String address) {
        return ProductServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    @Bean
    public PlotServiceGrpc.PlotServiceBlockingStub plotServiceBlockingStub(
            @Value("${spring.grpc.client.plot-channel.address}") String address
    ) {
        return PlotServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    @Bean
    public MetricServiceGrpc.MetricServiceBlockingStub metricServiceBlockingStub(
            @Value("${spring.grpc.client.metric-channel.address}") String address
    ) {
        return MetricServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    @Bean
    public MetricCategoryServiceGrpc.MetricCategoryServiceBlockingStub metricCategoryServiceBlockingStub(
            @Value("${spring.grpc.client.metric-channel.address}") String address
    ) {
        return MetricCategoryServiceGrpc.newBlockingStub(getManagedChannel(address));
    }

    private static ManagedChannel getManagedChannel(String address) {
        return ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build();
    }
}
