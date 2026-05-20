package com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "plot")
public class PlotEntity {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(name = "size")
    private Short size = 0;

    @JdbcTypeCode(SqlTypes.GEOMETRY)
    @Column(name = "center", columnDefinition = "GEOMETRY(POINT, 4326)")
    private Point center;

    @JdbcTypeCode(SqlTypes.GEOMETRY)
    @Column(name = "boundary", columnDefinition = "GEOMETRY(POLYGON, 4326)")
    private Polygon boundary;
}
