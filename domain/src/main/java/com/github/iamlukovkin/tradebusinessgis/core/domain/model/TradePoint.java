package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;
import com.github.iamlukovkin.tradebusinessgis.core.domain.Geometrical;

import java.util.Map;

public interface TradePoint extends Auditable, Geometrical {
    Long getId();
    Map<String, Object> getDetails();
}
