package com.github.iamlukovkin.tradebusinessgis.api.grpc.factory;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class ManagedChannelFactory {
    public ManagedChannel create(String address) {
        return ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build();
    }
}
