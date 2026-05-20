package com.github.iamlukovkin.tradebusinessgis.core.domain;

import java.util.Map;

public interface NameLocalized {
    Map<String, String> getNames();
    String getName(String locale);
}
