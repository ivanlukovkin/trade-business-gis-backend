package com.github.iamlukovkin.tradebusinessgis.metric;

import com.github.iamlukovkin.tradebusinessgis.metric.core.usecase.MetricCategoryUseCase;
import com.github.iamlukovkin.tradebusinessgis.metric.core.usecase.MetricUseCase;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.JpaMetricCategoryRepository;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.JpaMetricRepository;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.repository.MetricCategoryRepository;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.repository.MetricRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MetricGrpcServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MetricGrpcServiceApplication.class, args);
    }

    @Bean
    public MetricUseCase metricUseCase(MetricRepository repository) {
        return new MetricUseCase(new JpaMetricRepository(repository));
    }

    @Bean
    public MetricCategoryUseCase metricCategoryUseCase(MetricCategoryRepository repository) {
        return new MetricCategoryUseCase(new JpaMetricCategoryRepository(repository));
    }

}
