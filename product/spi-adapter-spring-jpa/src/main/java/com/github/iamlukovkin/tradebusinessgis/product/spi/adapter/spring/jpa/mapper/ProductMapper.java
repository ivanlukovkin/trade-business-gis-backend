package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.mapper;

import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toDomain(ProductEntity entity) {
        if (entity == null) return null;

        return new Product(
                entity.getId(),
                entity.getLocatedNames(),
                entity.getDescriptions(),
                entity.getCategory() != null ? entity.getCategory().getId() : null,
                entity.getIsPredefined()
        );
    }

    public ProductEntity toEntity(Product domain) {
        if (domain == null) return null;

        ProductEntity entity = new ProductEntity();
        entity.setId(domain.id());
        entity.setLocatedNames(domain.locatedNames());
        entity.setDescriptions(domain.descriptions());
        entity.setIsPredefined(domain.isPredefined());
        return entity;
    }
}

