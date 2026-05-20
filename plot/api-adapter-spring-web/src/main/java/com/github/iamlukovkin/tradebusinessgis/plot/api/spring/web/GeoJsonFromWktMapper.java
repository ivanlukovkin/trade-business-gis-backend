package com.github.iamlukovkin.tradebusinessgis.plot.api.spring.web;

import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.presentation.PlotMessage;
import org.geojson.Feature;
import org.geojson.FeatureCollection;
import org.geojson.LngLatAlt;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@Component
public class GeoJsonFromWktMapper {
    private final WKTReader reader = new WKTReader();

    public FeatureCollection mapPlots(Iterator<PlotMessage> plotsOfUnit) throws IllegalArgumentException {
        FeatureCollection collection = new FeatureCollection();
        plotsOfUnit.forEachRemaining(plot -> {
            try {
                collection.add(makeFeature(plot));
            } catch (ParseException ignored) {
                throw new IllegalArgumentException();
            }
        });
        return collection;
    }

    private Feature makeFeature(PlotMessage plot) throws ParseException {
        Geometry geometry = reader.read(plot.getBoundaryWkt());
        if (!(geometry instanceof Polygon polygon)) throw new IllegalArgumentException();
        Feature feature = new Feature();
        feature.setId(String.valueOf(plot.getId()));
        feature.setProperty("size", String.valueOf(plot.getSize()));
        org.geojson.Polygon geojsonPolygon = new org.geojson.Polygon();
        geojsonPolygon.setExteriorRing(toLngLatAltList(polygon.getExteriorRing()));
        for (int j = 0; j < polygon.getNumInteriorRing(); j++)
            geojsonPolygon.addInteriorRing(toLngLatAltList(polygon.getInteriorRingN(j)));
        feature.setGeometry(geojsonPolygon);
        return feature;
    }

    private List<LngLatAlt> toLngLatAltList(LinearRing ring) {
        return Arrays.stream(ring.getCoordinates())
                .map(coordinate -> new LngLatAlt(coordinate.x, coordinate.y))
                .toList();
    }

}
