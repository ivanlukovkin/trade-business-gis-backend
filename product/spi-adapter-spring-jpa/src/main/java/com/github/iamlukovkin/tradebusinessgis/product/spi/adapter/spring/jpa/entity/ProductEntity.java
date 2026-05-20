package com.github.iamlukovkin.tradebusinessgis.product.spi.adapter.spring.jpa.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "product")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "located_names", columnDefinition = "JSONB")
    @Builder.Default
    private Map<String, String> locatedNames = new HashMap<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "descriptions", columnDefinition = "JSONB")
    @Builder.Default
    private Map<String, String> descriptions = new HashMap<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category")
    private ProductCategoryEntity category;

    @Column(name = "is_predefined")
    private Boolean isPredefined;
}

