package com.github.iamlukovkin.tradebusinessgis.core.domain.model;

import com.github.iamlukovkin.tradebusinessgis.core.domain.Auditable;

import java.util.List;

public interface AppUser extends Auditable {
    String getEmail();
    String getUsername();
    String getEncryptedPassword();
    String getRole();
    String getFullName();
    List<Subscription> getSubscriptions();
    List<ShoppingCartItem> getShoppingCartItems();
}

