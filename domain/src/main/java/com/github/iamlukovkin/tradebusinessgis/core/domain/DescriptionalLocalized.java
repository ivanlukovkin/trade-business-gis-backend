package com.github.iamlukovkin.tradebusinessgis.core.domain;

import java.util.Map;

public interface DescriptionalLocalized {
    Map<String, String> getDescriptions();
    String getDescription(String locale);
}
