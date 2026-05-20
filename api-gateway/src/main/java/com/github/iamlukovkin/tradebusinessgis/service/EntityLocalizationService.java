package com.github.iamlukovkin.tradebusinessgis.service;

import java.util.List;

public interface EntityLocalizationService<Entity, Dto> {
    Dto localize(Entity entity, String locale);
    List<Dto> localize(List<Entity> entities, String locale);
}
