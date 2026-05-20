package com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.rest.client;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;
import com.google.protobuf.Empty;
import com.google.protobuf.Int64Value;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceClient implements ProductServicePort {

    private final ProductServiceGrpc.ProductServiceBlockingStub stub;

    private Product toDomain(ProductResponse response) {
        return new Product(
                response.getId(),
                response.getLocatedNamesMap(),
                response.getDescriptionsMap(),
                response.getCategoryId() != 0 ? response.getCategoryId() : null,
                response.getIsPredefined()
        );
    }

    @Override
    public Product create(Product product) {
        ProductRequest request = ProductRequest.newBuilder()
                .putAllLocatedNames(product.locatedNames())
                .putAllDescriptions(product.descriptions() != null ? product.descriptions() : Map.of())
                .setCategoryId(product.categoryId() != null ? product.categoryId() : 0L)
                .setIsPredefined(product.isPredefined() != null && product.isPredefined())
                .build();
        return toDomain(stub.createProduct(request));
    }

    @Override
    public Product update(Long id, Product product) {
        ProductRequest request = ProductRequest.newBuilder()
                .setId(id)
                .putAllLocatedNames(product.locatedNames())
                .putAllDescriptions(product.descriptions() != null ? product.descriptions() : Map.of())
                .setCategoryId(product.categoryId() != null ? product.categoryId() : 0L)
                .setIsPredefined(product.isPredefined() != null && product.isPredefined())
                .build();
        return toDomain(stub.updateProduct(request));
    }

    @Override
    public void delete(Long id) {
        var ignored = stub.deleteProduct(DeleteProductRequest.newBuilder().setId(id).build());
    }

    @Override
    public Optional<Product> findById(Long id) {
        try {
            return Optional.of(toDomain(stub.getProduct(GetProductRequest.newBuilder().setId(id).build())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Product> findAll(int page, int size) {
        GetAllProductsRequest request = GetAllProductsRequest.newBuilder()
                .setPage(page)
                .setSize(size)
                .build();
        return stub.getAllProducts(request).getProductsList().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByCategoryId(Long categoryId) {
        GetProductsByCategoryRequest request = GetProductsByCategoryRequest.newBuilder()
                .setCategoryId(categoryId)
                .build();
        return stub.getProductsByCategory(request).getProductsList().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByPredefined(Boolean predefined) {
        GetProductsByPredefinedRequest request = GetProductsByPredefinedRequest.newBuilder()
                .setPredefined(predefined)
                .build();
        return stub.getProductsByPredefined(request).getProductsList().stream()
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
        Int64Value response = stub.getProductCount(Empty.getDefaultInstance());
        return response.getValue();
    }
}