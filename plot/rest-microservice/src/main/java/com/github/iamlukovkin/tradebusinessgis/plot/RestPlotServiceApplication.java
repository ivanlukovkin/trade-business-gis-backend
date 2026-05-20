package com.github.iamlukovkin.tradebusinessgis.plot;

import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.PlotServiceGrpc;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RestPlotServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestPlotServiceApplication.class, args);
    }

    @Bean
    public PlotServiceGrpc.PlotServiceBlockingStub plotServiceBlockingStub(
            @Value("${spring.grpc.client.plot-service.address}")
            String address
    ) {
        return PlotServiceGrpc.newBlockingStub(ManagedChannelBuilder.forTarget(address)
                .usePlaintext()
                .build());
    }
}
