package com.github.iamlukovkin.tradebusinessgis.product;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductCategoryServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.api.ProductServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.grpc.GrpcProductCategoryServiceAdapter;
import com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.grpc.GrpcProductServiceAdapter;
import com.github.iamlukovkin.tradebusinessgis.product.core.usecase.ProductCategoryUseCase;
import com.github.iamlukovkin.tradebusinessgis.product.core.usecase.ProductUseCase;
import com.github.iamlukovkin.tradebusinessgis.product.spi.ProductCategoryRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.product.spi.ProductRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.mapper.ProductCategoryMapper;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.mapper.ProductMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductGrpcApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductGrpcApplication.class, args);
    }

    @Bean
    public ProductMapper productMapper() {
        return new ProductMapper();
    }

    @Bean
    public ProductCategoryMapper productCategoryMapper() {
        return new ProductCategoryMapper();
    }

    @Bean
    public ProductServicePort productServicePort(ProductRepositoryPort repositoryPort) {
        return new ProductUseCase(repositoryPort);
    }

    @Bean
    public ProductCategoryServicePort productCategoryServicePort(ProductCategoryRepositoryPort repositoryPort) {
        return new ProductCategoryUseCase(repositoryPort);
    }

    @Bean
    public GrpcProductServiceAdapter grpcProductServiceAdapter(ProductServicePort productServicePort) {
        return new GrpcProductServiceAdapter(productServicePort);
    }

    @Bean
    public GrpcProductCategoryServiceAdapter grpcProductCategoryServiceAdapter(ProductCategoryServicePort categoryServicePort) {
        return new GrpcProductCategoryServiceAdapter(categoryServicePort);
    }
}