package com.github.iamlukovkin.tradebusinessgis.service;

import com.github.iamlukovkin.tradebusinessgis.model.UserWebRequest;
import com.github.iamlukovkin.tradebusinessgis.model.UserWebResponse;
import com.github.iamlukovkin.tradebusinessgis.model.ProductModel;

import java.util.List;

public interface UserService {
    UserWebResponse create(UserWebRequest request);
    UserWebResponse update(Long userId, UserWebRequest userDto);
    UserWebResponse getCurrentUser();
    List<ProductModel> getProductsOfUser();
}
