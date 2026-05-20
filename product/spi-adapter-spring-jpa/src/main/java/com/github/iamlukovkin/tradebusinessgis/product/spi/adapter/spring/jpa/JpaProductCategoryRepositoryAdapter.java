package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa;

import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;
import com.github.iamlukovkin.tradebusinessgis.product.spi.ProductCategoryRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity.ProductCategoryEntity;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.mapper.ProductCategoryMapper;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.repository.ProductCategoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaProductCategoryRepositoryAdapter implements ProductCategoryRepositoryPort {

    private final ProductCategoryJpaRepository jpaRepository;
    private final ProductCategoryMapper mapper;

    @Override
    public ProductCategory save(ProductCategory category) {
        ProductCategoryEntity entity = mapper.toEntity(category);

        if (category.parentId() != null) {
            ProductCategoryEntity parent = jpaRepository.findById(category.parentId())
                    .orElseThrow(() -> new RuntimeException("Parent category not found"));
            entity.setParent(parent);
        }

        ProductCategoryEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<ProductCategory> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<ProductCategory> findAll(int page, int size) {
        return jpaRepository.findAllByOrderByIdAsc(PageRequest.of(page, size))
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductCategory> findRootCategories() {
        return jpaRepository.findByParentIsNull()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductCategory> findChildren(Long parentId) {
        return jpaRepository.findByParentId(parentId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
}
