package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.mapper;

import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity.ProductCategoryEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductCategoryMapper {

    public ProductCategory toDomain(ProductCategoryEntity entity) {
        if (entity == null) return null;

        return ProductCategory.builder()
                .id(entity.getId())
                .locatedNames(entity.getLocatedNames())
                .parentId(entity.getParent() != null ? entity.getParent().getId() : null)
                .build();
    }

    public ProductCategoryEntity toEntity(ProductCategory domain) {
        if (domain == null) return null;
        ProductCategoryEntity entity = new ProductCategoryEntity();
        entity.setId(domain.id());
        entity.setLocatedNames(domain.locatedNames());
        return entity;
    }
}
