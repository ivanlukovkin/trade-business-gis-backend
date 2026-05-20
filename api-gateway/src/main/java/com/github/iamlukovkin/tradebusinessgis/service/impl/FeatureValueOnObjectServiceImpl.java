package com.github.iamlukovkin.tradebusinessgis.service.impl;

import com.github.iamlukovkin.tradebusinessgis.dto.SelectedObjectsRequest;
import com.github.iamlukovkin.tradebusinessgis.query.ValueOfObjectOnMapOnDate;
import com.github.iamlukovkin.tradebusinessgis.query.ValuesOfSelectedObject;
import com.github.iamlukovkin.tradebusinessgis.repository.FeatureValueOnObjectRepository;
import com.github.iamlukovkin.tradebusinessgis.service.FeatureValueOnObjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeatureValueOnObjectServiceImpl implements FeatureValueOnObjectService {
    private final FeatureValueOnObjectRepository repository;

    @Override
    public Map<Long, Float> getDifferenceBetweenYearsByFeature(Long regionId, Long featureId,
            LocalDate yearBefore, LocalDate yearAfter) {
        List<ValueOfObjectOnMapOnDate> relations = repository.findDifferenceBetweenDatesOfFeature(
                regionId, featureId, yearBefore, yearAfter);
        return getObjectValuesMap(relations);
    }

    @Override
    public Map<Long, Float> getValuesOfRegion(Long featureId, Long regionId, Short size, LocalDate date) {
        List<ValueOfObjectOnMapOnDate> relations = repository.findValuesOfRegionPerMonth(
                featureId, regionId, size, date, size == 0);
        return getObjectValuesMap(relations);
    }

    @Override
    public Map<Long, Float> getValuesOfSelectedObject(Long objectId, LocalDate date) {
        List<ValuesOfSelectedObject> relations = repository.findValuesOfOSelectedObject(objectId, date);
        Map<Long, Float> map = new HashMap<>();
        relations.forEach(relation -> map.put(relation.getFeatureId(), relation.getValueOf()));
        return map;
    }

    @Override
    public List<LocalDate> getDatesOfLayer(Long layerId, Long regionId) {
        return repository.findDatesOfLayer(layerId, regionId);
    }

    @Override
    public List<LocalDate> getDatesOfFeature(Long featureId, Long regionId) {
        return repository.findDatesOfFeature(featureId, regionId);
    }

    @Override
    public Map<Long, Double> getMeasurementsOfAreaAndProduct(
            List<Long> objectIds,
            Long productId,
            LocalDate date) {
        var entries = repository.findValuesOfSelectedObjectsOnDate(objectIds, productId, date);
        Map<Long, Double> result = new HashMap<>();
        entries.forEach(entry -> result.put(entry.getFeatureId(), entry.getMeasurement()));
        return result;
    }

    private Map<Long, Float> getObjectValuesMap(List<ValueOfObjectOnMapOnDate> relations) {
        Map<Long, Float> map = new HashMap<>();
        relations.forEach(relation -> map.put(relation.getObjectId(), relation.getValueOf()));
        return map;
    }

    @Override
    public Map<Long, Float> getMeasurementsOfSelectedObjects(SelectedObjectsRequest request) {
        LocalDate dateOfRequest = request.getDateOf();
        List<Long> ids = request.getSelectedMapObjectIds();
        log.info("Searching aggregated values in {} of objects with ids: [{}]",
                dateOfRequest.toString(),
                ids.stream().map(String::valueOf).collect(Collectors.joining(",")));
        var relations = repository.findValuesOfSelectedObjects(ids, dateOfRequest);
        Map<Long, Float> map = new HashMap<>();
        relations.forEach(relation -> map.put(relation.getFeatureId(), relation.getValueOf()));
        return map;
    }
}
