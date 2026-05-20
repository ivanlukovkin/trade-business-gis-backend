package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;
import com.github.iamlukovkin.tradebusinessgis.core.domain.NameLocalized;

import java.util.List;

public interface ProductCategory extends Auditable, NameLocalized {
    Long getId();
    ProductCategory getParentCategory();
    List<ProductCategory> getChildren();
    List<Product> getProducts();
}
