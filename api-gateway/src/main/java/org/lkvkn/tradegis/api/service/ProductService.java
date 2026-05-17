package org.lkvkn.tradegis.api.service;

import org.lkvkn.tradegis.api.model.ProductModel;

import java.util.List;

public interface ProductService {
    List<ProductModel> getAllProducts();
    ProductModel getProductById(Long id);
    List<ProductModel> getPredefinedProducts();

    List<ProductModel> getNotPredefinedProducts();
}
