package com.github.iamlukovkin.tradebusinessgis.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @io.swagger.v3.oas.annotations.info.Info(
                title = "GeoSurf API",
                version = "2026.3.0",
                description = "API для работы с геоданными и H3 индексами. " +
                        "Предоставляет доступ к пространственным данным, характеристикам объектов " +
                        "и управлению пользователями."),
        servers = {
                @Server(url = "/", description = "Default Server URL"),
                @Server(url = "http://localhost:8080", description = "Local development server"),
                @Server(url = "https://geosurf.ru", description = "Production server"),})
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer",
        bearerFormat = "JWT", description = "JWT токен для авторизации. Получите токен через /auth/sign-in")
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info().title("GeoSurf API").version("2026.3.0")
                        .description("""
                                # GeoSurf API Documentation
                                
                                ## Основные возможности
                                * **Аутентификация** - JWT токены для доступа к API
                                * **Геоданные** - работа с H3 индексами и геометрией
                                * **Характеристики** - получение значений характеристик объектов
                                * **Продукты** - управление подписками и корзиной
                                
                                ## Форматы данных
                                * **JSON** - основной формат обмена данными
                                * **GeoJSON** - для геометрических объектов
                                * **WKT** - для пространственных запросов
                                
                                ## Коды ответов
                                * `200` - Успешный запрос
                                * `400` - Некорректные параметры
                                * `401` - Не авторизован
                                * `403` - Доступ запрещен
                                * `404` - Ресурс не найден
                                * `409` - Конфликт данных
                                * `500` - Внутренняя ошибка сервера
                                """))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new io.swagger.v3.oas.models.security.SecurityScheme()
                                .type(io.swagger.v3.oas.models.security.SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT токен для авторизации. Пример: Bearer eyJhbGciOiJIUzUxMiJ9...")))
                .addSecurityItem(new io.swagger.v3.oas.models.security.SecurityRequirement()
                        .addList("bearerAuth"));
    }
}