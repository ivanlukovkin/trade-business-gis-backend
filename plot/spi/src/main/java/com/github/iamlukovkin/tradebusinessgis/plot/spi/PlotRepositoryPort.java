package com.github.iamlukovkin.tradebusinessgis.plot.spi;

import com.github.iamlukovkin.tradebusinessgis.plot.domain.Plot;

import java.util.List;

public interface PlotRepositoryPort {
    List<Plot> findByAdministrativeUnit(Long administrativeUnitId);
    List<Short> findPlotSizesOfAdministrativeUnit(Long unitId);
}
