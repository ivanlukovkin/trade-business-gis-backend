package com.github.iamlukovkin.tradebusinessgis.mapper;

import com.github.iamlukovkin.tradebusinessgis.model.ProductCategoryModel;
import org.lkvkn.tradegis.proto.product.ProductCategory;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class ProductCategoryModelMapper implements Function<ProductCategory, ProductCategoryModel> {

    @Override
    public ProductCategoryModel apply(ProductCategory productCategory) {
        return ProductCategoryModel.builder()
                .id(productCategory.getId())
                .locatedNames(productCategory.getLocatedNamesMap())
                .parent(productCategory.hasParent() ? apply(productCategory.getParent()) : null)
                .build();
    }
}
