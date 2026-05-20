package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity.ProductCategoryEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductCategoryJpaRepository extends JpaRepository<ProductCategoryEntity, Long> {

    List<ProductCategoryEntity> findAllByOrderByIdAsc(Pageable pageable);

    List<ProductCategoryEntity> findByParentIsNull();

    List<ProductCategoryEntity> findByParentId(Long parentId);
}
