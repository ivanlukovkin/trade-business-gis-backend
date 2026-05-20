package com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "metric")
public class MetricEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregation_type")
    private String aggregationType;

    @Column(name = "code", unique = true)
    private String code;

    @Builder.Default
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "located_names", columnDefinition = "JSONB")
    private Map<String, String> locatedNames = new HashMap<>();

    @Builder.Default
    @ManyToMany(mappedBy = "metrics", fetch = FetchType.LAZY)
    private Set<MetricCategoryEntity> categories = new HashSet<>();
}
