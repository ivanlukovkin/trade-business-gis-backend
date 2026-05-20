package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;
import com.github.iamlukovkin.tradebusinessgis.core.domain.DescriptionalLocalized;
import com.github.iamlukovkin.tradebusinessgis.core.domain.NameLocalized;

import java.util.List;

public interface Metric extends Auditable, NameLocalized, DescriptionalLocalized {
    Long getId();
    String getCode();
    String getAggregationType();
    List<MetricCategory> getCategories();
}
