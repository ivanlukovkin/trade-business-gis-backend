package com.github.iamlukovkin.tradebusinessgis.product.api;

import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;

import java.util.List;
import java.util.Optional;

public interface ProductCategoryServicePort {
    ProductCategory create(ProductCategory category);
    ProductCategory update(Long id, ProductCategory category);
    void delete(Long id);
    Optional<ProductCategory> findById(Long id);
    List<ProductCategory> findAll(int page, int size);
    List<ProductCategory> findRootCategories();
    List<ProductCategory> findChildren(Long parentId);
    boolean existsById(Long id);
    long count();
}
