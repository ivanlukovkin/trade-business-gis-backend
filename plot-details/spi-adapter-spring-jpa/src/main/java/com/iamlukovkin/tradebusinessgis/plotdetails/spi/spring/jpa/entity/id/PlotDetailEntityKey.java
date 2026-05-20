package com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.entity.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.time.OffsetDateTime;

@Embeddable
public class PlotDetailEntityKey {
    @Column(name = "metric_id", nullable = false)
    private Long metricId;

    @Column(name = "plot_id", nullable = false)
    private Long plotId;

    @Column(name = "date_of", nullable = false)
    private OffsetDateTime dateOf;
}
