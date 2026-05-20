package com.github.iamlukovkin.tradebusinessgis.plot.domain;

import java.util.Map;

public record AdministrativeUnit(
    Long id,
    String boundaryWkt,
    String centerWkt,
    Boolean isPredefined,
    Map<String, String> locatedNames
) {
}
