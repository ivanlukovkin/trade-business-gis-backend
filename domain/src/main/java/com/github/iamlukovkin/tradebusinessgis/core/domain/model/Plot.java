package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;
import com.github.iamlukovkin.tradebusinessgis.core.domain.Geometrical;

import java.util.List;

public interface Plot extends Auditable, Geometrical {
    Long getId();
    Short getSize();
    List<MapDetailByMetric> getDetailsByMetrics();
    List<RegionUnit> getAdministrativeUnits();
}
