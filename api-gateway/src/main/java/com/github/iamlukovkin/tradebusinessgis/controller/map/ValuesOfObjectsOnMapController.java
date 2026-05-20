package com.github.iamlukovkin.tradebusinessgis.controller.map;

import com.github.iamlukovkin.tradebusinessgis.dto.SelectedObjectsRequest;
import com.github.iamlukovkin.tradebusinessgis.service.FeatureValueOnObjectService;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "map/values", produces = MediaType.APPLICATION_JSON_VALUE)
public class ValuesOfObjectsOnMapController {

    private final FeatureValueOnObjectService service;

    @GetMapping("/of-region")
    public ResponseEntity<Map<Long, Float>> getFeatureValueOfRegion(
            @RequestParam("feature") Long featureId,
            @RequestParam("region") Long regionId,
            @RequestParam("date") LocalDate date,
            @RequestParam(name = "size", required = false, defaultValue = "0") Short size) {
        return ResponseEntity.ok(service.getValuesOfRegion(featureId, regionId, size, date));
    }

    @GetMapping("/difference-between-years")
    public ResponseEntity<Map<Long, Float>> getDifferenceBetweenYears(@RequestParam("feature-id") Long featureId, @RequestParam("region-id") Long regionId, @RequestParam("before") LocalDate before, @RequestParam("after") LocalDate after) {
        return ResponseEntity.ok(service.getDifferenceBetweenYearsByFeature(regionId, featureId, before, after));
    }

    @GetMapping("/values-of-picked-area")
    public ResponseEntity<Map<Long, Float>> getFeatureValueOfPickedArea(@RequestParam("object-id") Long objectId, @RequestParam("date") LocalDate date) {
        return ResponseEntity.ok(service.getValuesOfSelectedObject(objectId, date));
    }

    @GetMapping("/dates-of-layer")
    public ResponseEntity<List<LocalDate>> getDatesOfLayer(@RequestParam("layer") Long layerId, @RequestParam("region") Long regionId) {
        return ResponseEntity.ok(service.getDatesOfLayer(layerId, regionId));
    }

    @GetMapping("/dates-of-feature")
    public ResponseEntity<List<LocalDate>> getDatesOfFeature(@Parameter(description = "ID характеристики", required = true, example = "34") @RequestParam("feature") Long featureId,

                                                             @Parameter(description = "ID региона", required = true, example = "-1") @RequestParam("region") Long regionId) {
        return ResponseEntity.ok(service.getDatesOfFeature(featureId, regionId));
    }

    @GetMapping("/measurements")
    public ResponseEntity<Map<Long, Double>> getMeasurementsInArea(@RequestParam("ids") List<Long> objectIds, @RequestParam("product") Long productId, @RequestParam("date") LocalDate date) {
        return ResponseEntity.ok(service.getMeasurementsOfAreaAndProduct(objectIds, productId, date));
    }

    @GetMapping("/of-selected-objects")
    public ResponseEntity<Map<Long, Float>> getMeasurementsOfSelectedObjects(@RequestBody SelectedObjectsRequest request) {
        return ResponseEntity.ok(service.getMeasurementsOfSelectedObjects(request));
    }
}