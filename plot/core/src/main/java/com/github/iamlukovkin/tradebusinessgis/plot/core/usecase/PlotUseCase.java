package com.github.iamlukovkin.tradebusinessgis.plot.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.plot.api.PlotServicePort;
import com.github.iamlukovkin.tradebusinessgis.plot.domain.Plot;
import com.github.iamlukovkin.tradebusinessgis.plot.spi.PlotRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class PlotUseCase implements PlotServicePort {

    private final PlotRepositoryPort plotRepositoryPort;

    @Override
    public List<Plot> findByAdministrativeUnit(Long administrativeUnitId) {
        return plotRepositoryPort.findByAdministrativeUnit(administrativeUnitId);
    }

    @Override
    public List<Short> findPlotSizesOfAdministrativeUnit(Long unitId) {
        return plotRepositoryPort.findPlotSizesOfAdministrativeUnit(unitId);
    }

}
