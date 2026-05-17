package org.lkvkn.tradegis.userservice;

import io.grpc.ManagedChannelBuilder;
import org.lkvkn.tradegis.grpc.util.TimestampMapper;
import org.lkvkn.tradegis.proto.product.ProductServiceGrpc;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Bean
    public TimestampMapper timestampMapper() {
        return new TimestampMapper();
    }

    @Bean
    public ProductServiceGrpc.ProductServiceBlockingStub productServiceBlockingStub(
            @Value("${spring.grpc.client.product-channel.address}") String address) {
        return ProductServiceGrpc.newBlockingStub(ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build());
    }
}
