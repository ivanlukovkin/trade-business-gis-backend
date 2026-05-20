package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.rest.config;

import com.github.iamlukovkin.tradebusinessgis.user.grpc.CartServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.user.grpc.UserServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcClientConfig {

    @Bean
    public UserServiceGrpc.UserServiceBlockingStub userServiceBlockingStub(
            @Value("${spring.grpc.client.user-service.address}") String address) {
        ManagedChannel channel = ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build();
        return UserServiceGrpc.newBlockingStub(channel);
    }

    @Bean
    public CartServiceGrpc.CartServiceBlockingStub cartServiceBlockingStub(
            @Value("${spring.grpc.client.user-service.address}") String address) {
        ManagedChannel channel = ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build();
        return CartServiceGrpc.newBlockingStub(channel);
    }
}