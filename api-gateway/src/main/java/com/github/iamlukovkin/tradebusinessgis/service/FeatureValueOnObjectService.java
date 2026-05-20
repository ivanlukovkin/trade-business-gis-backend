package com.github.iamlukovkin.tradebusinessgis.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.github.iamlukovkin.tradebusinessgis.dto.SelectedObjectsRequest;

public interface FeatureValueOnObjectService {
    Map<Long, Float> getDifferenceBetweenYearsByFeature(Long regionId, Long featureId, LocalDate yearBefore,
            LocalDate yearAfter);
    Map<Long, Float> getValuesOfSelectedObject(Long objectId, LocalDate date);
    List<LocalDate> getDatesOfLayer(Long layerId, Long regionId);
    List<LocalDate> getDatesOfFeature(Long featureId, Long regionId);
    Map<Long, Double> getMeasurementsOfAreaAndProduct(List<Long> objectIds, Long productId, LocalDate date);
    Map<Long, Float> getValuesOfRegion(Long featureId, Long regionId, Short size, LocalDate date);
    Map<Long, Float> getMeasurementsOfSelectedObjects(SelectedObjectsRequest request);
}
