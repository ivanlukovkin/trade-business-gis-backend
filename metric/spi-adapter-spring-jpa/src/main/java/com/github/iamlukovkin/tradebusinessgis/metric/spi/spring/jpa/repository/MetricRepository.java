package com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.entity.MetricEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MetricRepository extends JpaRepository<MetricEntity, Long> {
    @Query("SELECT m FROM MetricEntity m JOIN m.categories c WHERE c.id = :categoryId")
    List<MetricEntity> findMetricsByCategoryId(@Param("categoryId") Long categoryId);
}
