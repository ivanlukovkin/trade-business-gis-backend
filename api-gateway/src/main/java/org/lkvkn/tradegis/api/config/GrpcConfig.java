package org.lkvkn.tradegis.api.config;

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

    private static ManagedChannel getManagedChannel(String address) {
        return ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build();
    }
}
