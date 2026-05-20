package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.product.grpc.GetProductReferenceRequest;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.ProductReference;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class ProductServiceClient {

    private ProductServiceGrpc.ProductServiceBlockingStub stub;
    private ManagedChannel channel;

    @Setter
    @Value("${spring.grpc.client.product-service.address}")
    private String productServiceAddress;

    @PostConstruct
    public void init() {
        channel = ManagedChannelBuilder.forTarget(productServiceAddress)
                .usePlaintext()
                .build();
        stub = ProductServiceGrpc.newBlockingStub(channel);
    }

    @PreDestroy
    public void destroy() {
        if (channel != null && !channel.isShutdown()) {
            channel.shutdown();
        }
    }

    public ProductReference getProductReference(Long productId, String locale) {
        GetProductReferenceRequest request = GetProductReferenceRequest.newBuilder()
                .setId(productId)
                .setLocale(locale != null ? locale : "ru")
                .build();
        return stub.getProductReference(request);
    }
}