package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;

public interface ShoppingCartItem extends Auditable {
    AppUser getUser();
    Product getProduct();
    RegionUnit getAdministrativeUnit();
}
