package com.github.iamlukovkin.tradebusinessgis.core.domain;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Point;

public interface Geometrical {
    Point getCenter();
    Geometry getBoundary();
}
