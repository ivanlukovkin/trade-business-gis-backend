package com.github.iamlukovkin.tradebusinessgis.core.api.service;

import com.github.iamlukovkin.tradebusinessgis.core.api.dto.request.AppUserCreateRequest;
import com.github.iamlukovkin.tradebusinessgis.core.api.dto.response.UserAuthResponse;
import com.github.iamlukovkin.tradebusinessgis.core.domain.model.AppUser;
import com.github.iamlukovkin.tradebusinessgis.core.domain.model.Product;

import java.util.List;

public interface UserService {
    AppUser create(AppUserCreateRequest request);
    AppUser read(Long id);
    AppUser read(String username);
    UserAuthResponse getUserAuthDetails();
    List<Product> getProductsOfUser();
    void addProduct(Product product);
}
