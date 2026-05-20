package com.github.iamlukovkin.tradebusinessgis.product.api;

import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;

import java.util.List;
import java.util.Optional;

public interface ProductServicePort {
    Product create(Product product);

    Product update(Long id, Product product);

    void delete(Long id);

    Optional<Product> findById(Long id);

    List<Product> findAll(int page, int size);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByPredefined(Boolean predefined);

    boolean existsById(Long id);

    long count();
}

