package org.lkvkn.tradegis.api.service;

import org.lkvkn.tradegis.api.model.UserWebRequest;
import org.lkvkn.tradegis.api.model.UserWebResponse;
import org.lkvkn.tradegis.api.model.ProductModel;

import java.util.List;

public interface UserService {
    UserWebResponse create(UserWebRequest request);
    UserWebResponse update(Long userId, UserWebRequest userDto);
    UserWebResponse getCurrentUser();
    List<ProductModel> getProductsOfUser();
}
