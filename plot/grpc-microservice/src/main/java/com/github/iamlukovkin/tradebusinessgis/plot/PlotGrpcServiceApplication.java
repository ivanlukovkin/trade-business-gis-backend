package com.github.iamlukovkin.tradebusinessgis.plot;

import com.github.iamlukovkin.tradebusinessgis.plot.core.usecase.PlotUseCase;
import com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.repository.JpaPlotRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.repository.PlotJpaRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PlotGrpcServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlotGrpcServiceApplication.class, args);
    }

    @Bean
    public PlotUseCase plotUseCase(PlotJpaRepository repository) {
        return new PlotUseCase(new JpaPlotRepositoryPort(repository));
    }

}
