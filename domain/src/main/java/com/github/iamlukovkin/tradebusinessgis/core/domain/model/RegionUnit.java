package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;
import com.github.iamlukovkin.tradebusinessgis.core.domain.Geometrical;
import com.github.iamlukovkin.tradebusinessgis.core.domain.NameLocalized;
import com.github.iamlukovkin.tradebusinessgis.core.domain.Predefined;

import java.util.List;

public interface RegionUnit
        extends Auditable, Geometrical, NameLocalized, Predefined {
    List<MetricCategory> getCategories();
    List<Product> getProducts();
    List<Plot> getIncludedPlots();
}
