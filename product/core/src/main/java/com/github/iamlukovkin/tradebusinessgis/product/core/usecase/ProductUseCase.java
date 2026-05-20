package com.github.iamlukovkin.tradebusinessgis.product.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;
import com.github.iamlukovkin.tradebusinessgis.product.spi.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class ProductUseCase implements ProductServicePort {

    private final ProductRepositoryPort repository;

    @Override
    public Product create(Product product) {
        validateProduct(product);
        return repository.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        Product updated = new Product(
                id,
                product.locatedNames(),
                product.descriptions(),
                product.categoryId(),
                product.isPredefined()
        );
        return repository.save(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Product> findAll(int page, int size) {
        return repository.findAll(page, size);
    }

    @Override
    public List<Product> findByCategoryId(Long categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    @Override
    public List<Product> findByPredefined(Boolean predefined) {
        return repository.findByPredefined(predefined);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }

    private void validateProduct(Product product) {
        if (product.locatedNames() == null || product.locatedNames().isEmpty()) {
            throw new RuntimeException("Product located names cannot be empty");
        }
    }
}

