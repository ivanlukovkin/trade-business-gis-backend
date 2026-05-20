package com.github.iamlukovkin.tradebusinessgis.product.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductCategoryServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;
import com.github.iamlukovkin.tradebusinessgis.product.spi.ProductCategoryRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class ProductCategoryUseCase implements ProductCategoryServicePort {

    private final ProductCategoryRepositoryPort repository;

    @Override
    public ProductCategory create(ProductCategory category) {
        return repository.save(category);
    }

    @Override
    public ProductCategory update(Long id, ProductCategory category) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product category not found with id: " + id);
        }
        ProductCategory updated = ProductCategory.builder()
                .id(id)
                .locatedNames(category.locatedNames())
                .parentId(category.parentId())
                .build();
        return repository.save(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product category not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Optional<ProductCategory> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<ProductCategory> findAll(int page, int size) {
        return repository.findAll(page, size);
    }

    @Override
    public List<ProductCategory> findRootCategories() {
        return repository.findRootCategories();
    }

    @Override
    public List<ProductCategory> findChildren(Long parentId) {
        return repository.findChildren(parentId);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }
}
