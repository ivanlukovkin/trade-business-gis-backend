package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;
import com.github.iamlukovkin.tradebusinessgis.core.domain.DescriptionalLocalized;
import com.github.iamlukovkin.tradebusinessgis.core.domain.NameLocalized;
import com.github.iamlukovkin.tradebusinessgis.core.domain.Predefined;

import java.util.List;

public interface Product
        extends Auditable, NameLocalized, DescriptionalLocalized, Predefined {
    Long getId();
    ProductCategory getCategory();
    List<Subscription> getExistsSubscriptions();
    List<MetricCategory> getMetricCategories();
    List<ShoppingCartItem> getShoppingCarts();
}
