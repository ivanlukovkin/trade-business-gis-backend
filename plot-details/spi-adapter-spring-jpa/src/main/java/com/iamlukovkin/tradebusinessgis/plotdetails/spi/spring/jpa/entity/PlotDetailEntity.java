package com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.entity;

import com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa.entity.id.PlotDetailEntityKey;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "plot_detail")
public class PlotDetailEntity {
    @EmbeddedId
    private PlotDetailEntityKey key;
    private Double measurement;
}
