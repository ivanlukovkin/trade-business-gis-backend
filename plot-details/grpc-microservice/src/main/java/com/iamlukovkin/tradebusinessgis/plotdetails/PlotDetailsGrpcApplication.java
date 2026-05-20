package com.iamlukovkin.tradebusinessgis.plotdetails;

import com.iamlukovkin.tradebusinessgis.plotdetails.core.usecase.PlotDetailsUseCase;
import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.repository.JpaPlotDetailsRepository;
import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.repository.PlotDetailRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PlotDetailsGrpcApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlotDetailsGrpcApplication.class, args);
    }

    @Bean
    public PlotDetailsUseCase plotDetailsUseCase(PlotDetailRepository repository) {
        return new PlotDetailsUseCase(new JpaPlotDetailsRepository(repository));
    }

}
