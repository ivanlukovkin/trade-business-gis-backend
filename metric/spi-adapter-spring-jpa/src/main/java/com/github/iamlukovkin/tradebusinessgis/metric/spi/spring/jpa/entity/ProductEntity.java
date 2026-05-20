package com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "product")
public class ProductEntity {
    @Id
    private Long id;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "products")
    private Set<MetricCategoryEntity> categories = new HashSet<>();
}
