package com.github.iamlukovkin.tradebusinessgis.user;

import com.github.iamlukovkin.tradebusinessgis.user.api.CartServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.api.UserServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.grpc.GrpcCartServiceAdapter;
import com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.grpc.GrpcUserServiceAdapter;
import com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.grpc.ProductServiceClient;
import com.github.iamlukovkin.tradebusinessgis.user.core.usecase.CartUseCase;
import com.github.iamlukovkin.tradebusinessgis.user.core.usecase.UserUseCase;
import com.github.iamlukovkin.tradebusinessgis.user.spi.CartRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.user.spi.UserRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.mapper.UserMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UserGrpcApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserGrpcApplication.class, args);
    }

    @Bean
    public UserMapper userMapper() {
        return new UserMapper();
    }

    @Bean
    public UserServicePort userServicePort(UserRepositoryPort repositoryPort) {
        return new UserUseCase(repositoryPort);
    }

    @Bean
    public CartServicePort cartServicePort(CartRepositoryPort repositoryPort) {
        return  new CartUseCase(repositoryPort);
    }

    @Bean
    public GrpcUserServiceAdapter grpcUserServiceAdapter(UserServicePort userServicePort) {
        return new GrpcUserServiceAdapter(userServicePort);
    }

    @Bean
    public GrpcCartServiceAdapter grpcCartServiceAdapter(
            CartServicePort servicePort,
            ProductServiceClient productServiceClient) {
        return new GrpcCartServiceAdapter(servicePort, productServiceClient);
    }

    @Bean
    public ProductServiceClient productServiceClient() {
        return new ProductServiceClient();
    }
}