package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa;

import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;
import com.github.iamlukovkin.tradebusinessgis.product.spi.ProductRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity.ProductEntity;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.mapper.ProductMapper;
import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository jpaRepository;
    private final ProductMapper mapper;

    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll(int page, int size) {
        return jpaRepository.findAllByOrderByIdAsc(PageRequest.of(page, size))
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByCategoryId(Long categoryId) {
        return jpaRepository.findByCategoryId(categoryId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByPredefined(Boolean predefined) {
        return jpaRepository.findByIsPredefined(predefined)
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

