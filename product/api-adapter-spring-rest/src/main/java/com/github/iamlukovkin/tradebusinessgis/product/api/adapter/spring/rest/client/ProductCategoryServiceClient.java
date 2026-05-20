package com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.rest.client;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductCategoryServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;
import com.google.protobuf.Empty;
import com.google.protobuf.Int64Value;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductCategoryServiceClient implements ProductCategoryServicePort {

    private final ProductCategoryServiceGrpc.ProductCategoryServiceBlockingStub stub;

    private ProductCategory toDomain(ProductCategoryResponse response) {
        return new ProductCategory(
                response.getId(),
                response.getCode(),
                response.getLocatedNamesMap(),
                response.hasParentId() ? response.getParentId() : null,
                response.getIsPredefined()
        );
    }

    @Override
    public ProductCategory create(ProductCategory category) {
        ProductCategoryRequest.Builder builder = ProductCategoryRequest.newBuilder()
                .setCode(category.code())
                .putAllLocatedNames(category.locatedNames())
                .setIsPredefined(category.isPredefined() != null && category.isPredefined());
        if (category.parentId() != null) {
            builder.setParentId(category.parentId());
        }
        return toDomain(stub.createCategory(builder.build()));
    }

    @Override
    public ProductCategory update(Long id, ProductCategory category) {
        ProductCategoryRequest.Builder builder = ProductCategoryRequest.newBuilder()
                .setId(id)
                .setCode(category.code())
                .putAllLocatedNames(category.locatedNames())
                .setIsPredefined(category.isPredefined() != null && category.isPredefined());
        if (category.parentId() != null) {
            builder.setParentId(category.parentId());
        }
        return toDomain(stub.updateCategory(builder.build()));
    }

    @Override
    public void delete(Long id) {
        var ignored = stub.deleteCategory(DeleteProductCategoryRequest.newBuilder().setId(id).build());
    }

    @Override
    public Optional<ProductCategory> findById(Long id) {
        try {
            return Optional.of(toDomain(stub.getCategory(GetProductCategoryRequest.newBuilder().setId(id).build())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<ProductCategory> findByCode(String code) {
        try {
            return Optional.of(toDomain(stub.getCategoryByCode(
                    GetProductCategoryByCodeRequest.newBuilder().setCode(code).build())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<ProductCategory> findAll(int page, int size) {
        GetAllProductCategoriesRequest request = GetAllProductCategoriesRequest.newBuilder()
                .setPage(page)
                .setSize(size)
                .build();
        return stub.getAllCategories(request).getCategoriesList().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductCategory> findRootCategories() {
        return stub.getRootCategories(GetRootCategoriesRequest.newBuilder().build())
                .getCategoriesList().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductCategory> findChildren(Long parentId) {
        GetChildrenCategoriesRequest request = GetChildrenCategoriesRequest.newBuilder()
                .setParentId(parentId)
                .build();
        return stub.getChildrenCategories(request).getCategoriesList().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long id) {
        try {
            findById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public long count() {
        Int64Value response = stub.getCategoryCount(Empty.getDefaultInstance());
        return response.getValue();
    }
}