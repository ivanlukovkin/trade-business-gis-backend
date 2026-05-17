package org.lkvkn.tradegis.productservice;

import org.springframework.stereotype.Service;

@Service
public class ProductCategoryEntityService {

    public org.lkvkn.tradegis.proto.product.ProductCategory getResponse(ProductCategory category) {
        if (category == null)
            return org.lkvkn.tradegis.proto.product.ProductCategory.getDefaultInstance();
        return getBuilder(category).build();
    }

    private org.lkvkn.tradegis.proto.product.ProductCategory.Builder getBuilder(ProductCategory category) {
        var builder = org.lkvkn.tradegis.proto.product.ProductCategory.newBuilder()
                .setId(category.getId())
                .putAllLocatedNames(category.getLocatedNames());
        if (category.getParent() != null) {
            builder.setParent(getBuilder(category.getParent()).build());
        }
        return builder;
    }
}
