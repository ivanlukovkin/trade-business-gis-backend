package com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "administrative_unit")
public class AdministrativeUnit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JdbcTypeCode(SqlTypes.GEOMETRY)
    @Column(name = "boundary", columnDefinition = "GEOMETRY(POLYGON, 4326)")
    private Polygon boundary;

    @JdbcTypeCode(SqlTypes.GEOMETRY)
    @Column(name = "center", columnDefinition = "GEOMETRY(POINT, 4326)")
    private Point center;

    @Builder.Default
    @Column(name = "is_predefined")
    private Boolean isPredefined = false;

    @Builder.Default
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "located_names", columnDefinition = "JSONB")
    private Map<String, String> locatedNames = new HashMap<>();
}
