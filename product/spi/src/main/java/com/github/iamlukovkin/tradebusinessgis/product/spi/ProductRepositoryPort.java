package com.github.iamlukovkin.tradebusinessgis.product.spi;

import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {
    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll(int page, int size);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByPredefined(Boolean predefined);

    void deleteById(Long id);

    boolean existsById(Long id);

    long count();
}

