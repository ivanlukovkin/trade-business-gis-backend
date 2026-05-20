package com.github.iamlukovkin.tradebusinessgis.plot.domain;

import lombok.Builder;

@Builder
public record Plot (
    Long id,
    Short size,
    String centerWkt,
    String boundaryWkt
) {}
