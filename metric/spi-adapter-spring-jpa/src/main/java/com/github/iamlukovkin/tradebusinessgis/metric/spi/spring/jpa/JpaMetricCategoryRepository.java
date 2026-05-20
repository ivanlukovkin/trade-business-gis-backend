package com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.MetricCategory;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.MetricCategoryRepositorySpi;
import com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.repository.MetricCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JpaMetricCategoryRepository implements MetricCategoryRepositorySpi {
    private final MetricCategoryRepository repository;

    @Override
    @Transactional
    public List<MetricCategory> findCategoriesByProductId(Long productId) {
        return repository.findCategoriesByProductIdWithParent(productId)
                .stream()
                .map(category -> MetricCategory.builder()
                        .id(category.getId())
                        .locatedNames(category.getLocatedNames())
                        .parentId(category.getParent() == null ? null : category.getParent().getId())
                        .build())
                .toList();
    }
}
