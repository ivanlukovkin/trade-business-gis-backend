package com.github.iamlukovkin.tradebusinessgis.plot.api;

import com.github.iamlukovkin.tradebusinessgis.plot.domain.Plot;

import java.util.List;

public interface PlotServicePort {
    List<Plot> findByAdministrativeUnit(Long administrativeUnitId);
    List<Short> findPlotSizesOfAdministrativeUnit(Long unitId);
}
