package com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.plot.domain.Plot;
import com.github.iamlukovkin.tradebusinessgis.plot.spi.PlotRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JpaPlotRepositoryPort implements PlotRepositoryPort {

    private final PlotJpaRepository jpaRepository;

    @Override
    public List<Plot> findByAdministrativeUnit(Long administrativeUnitId) {
        return jpaRepository.findByAdministrativeUnit(administrativeUnitId)
                .stream()
                .map(plotEntity -> Plot.builder()
                        .id(plotEntity.getId())
                        .size(plotEntity.getSize())
                        .centerWkt(plotEntity.getCenter() == null ? "" : plotEntity.getCenter().toText())
                        .boundaryWkt(plotEntity.getBoundary() == null ? "" : plotEntity.getBoundary().toText())
                        .build())
                .toList();
    }

    @Override
    public List<Short> findPlotSizesOfAdministrativeUnit(Long unitId) {
        return jpaRepository.findPlotSizesOfAdministrativeUnit(unitId);
    }

}
