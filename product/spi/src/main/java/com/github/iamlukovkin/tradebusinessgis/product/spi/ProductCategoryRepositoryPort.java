package com.github.iamlukovkin.tradebusinessgis.product.spi;

import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;

import java.util.List;
import java.util.Optional;

public interface ProductCategoryRepositoryPort {
    ProductCategory save(ProductCategory category);

    Optional<ProductCategory> findById(Long id);

    List<ProductCategory> findAll(int page, int size);

    List<ProductCategory> findRootCategories();

    List<ProductCategory> findChildren(Long parentId);

    void deleteById(Long id);

    boolean existsById(Long id);

    long count();
}
