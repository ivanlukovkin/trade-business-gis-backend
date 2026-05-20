package com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.entity.MetricCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MetricCategoryRepository extends JpaRepository<MetricCategoryEntity, Long> {
    @Query("""
            SELECT c
            FROM MetricCategoryEntity c
                LEFT JOIN FETCH c.parent
                JOIN c.products p
            WHERE p.id = :productId
            """)
    List<MetricCategoryEntity> findCategoriesByProductIdWithParent(@Param("productId") Long productId);
}
