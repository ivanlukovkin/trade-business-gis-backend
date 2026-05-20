package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;

import java.time.OffsetDateTime;

public interface Subscription extends Auditable {
    AppUser getOwner();
    Product getProduct();
    OffsetDateTime getValidUntil();
    RegionUnit getAdministrativeUnit();
}
