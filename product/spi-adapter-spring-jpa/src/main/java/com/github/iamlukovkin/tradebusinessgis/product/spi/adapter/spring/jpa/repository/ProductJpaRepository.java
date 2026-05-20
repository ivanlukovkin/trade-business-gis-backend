package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity.ProductEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findAllByOrderByIdAsc(Pageable pageable);

    List<ProductEntity> findByCategoryId(Long categoryId);

    List<ProductEntity> findByIsPredefined(Boolean predefined);
}

