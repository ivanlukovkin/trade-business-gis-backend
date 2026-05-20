package com.github.iamlukovkin.tradebusinessgis.plot.api.spring.web;

import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.PlotByAdministrativeUnitRequest;
import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.PlotServiceGrpc;
import lombok.RequiredArgsConstructor;
import org.geojson.FeatureCollection;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("plot")
public class PlotRestController {
    private final PlotServiceGrpc.PlotServiceBlockingStub stub;
    private final GeoJsonFromWktMapper geoJsonFromWktMapper;

    @GetMapping("/of-administrative-unit/{id}")
    public ResponseEntity<FeatureCollection> getPlotsOfAdministrativeUnit(@PathVariable("id") Long unitId) {
        return ResponseEntity.ok(geoJsonFromWktMapper.mapPlots(stub.getByAdministrativeUnit(
                PlotByAdministrativeUnitRequest.newBuilder()
                        .setAdministrativeUnitId(unitId)
                        .build())));
    }

    @GetMapping("/sizes/of-administrative-unit/{id}")
    public ResponseEntity<List<Integer>> findPlotSizesOfAdministrativeUnit(@PathVariable("id") Long unitId) {
        return ResponseEntity.ok(stub.findPlotSizesOfAdministrativeUnit(PlotByAdministrativeUnitRequest.newBuilder()
                        .setAdministrativeUnitId(unitId)
                        .build())
                .getSizesList());
    }
}
