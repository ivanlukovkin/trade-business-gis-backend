package com.github.iamlukovkin.tradebusinessgis.service;

import com.github.iamlukovkin.tradebusinessgis.model.ProductModel;

import java.util.List;

public interface ProductService {
    List<ProductModel> getAllProducts();
    ProductModel getProductById(Long id);
    List<ProductModel> getPredefinedProducts();

    List<ProductModel> getNotPredefinedProducts();
}
