package com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.product.shared.Product;
import com.google.protobuf.Empty;
import com.google.protobuf.Int64Value;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;
import java.util.Map;

@GrpcService
@RequiredArgsConstructor
public class GrpcProductServiceAdapter extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductServicePort productService;

    @Override
    public void createProduct(ProductRequest request, StreamObserver<ProductResponse> responseObserver) {
        Product product = new Product(
                null,
                request.getLocatedNamesMap(),
                request.getDescriptionsMap(),
                request.getCategoryId(),
                request.getIsPredefined()
        );

        Product created = productService.create(product);
        responseObserver.onNext(toProto(created));
        responseObserver.onCompleted();
    }

    @Override
    public void updateProduct(ProductRequest request, StreamObserver<ProductResponse> responseObserver) {
        Product product = new Product(
                null,
                request.getLocatedNamesMap(),
                request.getDescriptionsMap(),
                request.getCategoryId(),
                request.getIsPredefined()
        );

        Product updated = productService.update(request.getId(), product);
        responseObserver.onNext(toProto(updated));
        responseObserver.onCompleted();
    }

    @Override
    public void deleteProduct(DeleteProductRequest request, StreamObserver<Empty> responseObserver) {
        productService.delete(request.getId());
        responseObserver.onNext(Empty.getDefaultInstance());
        responseObserver.onCompleted();
    }

    @Override
    public void getProduct(GetProductRequest request, StreamObserver<ProductResponse> responseObserver) {
        productService.findById(request.getId())
                .ifPresent(product -> responseObserver.onNext(toProto(product)));
        responseObserver.onCompleted();
    }

    @Override
    public void getAllProducts(GetAllProductsRequest request, StreamObserver<ProductsResponse> responseObserver) {
        List<Product> products = productService.findAll(request.getPage(), request.getSize());
        long total = productService.count();

        ProductsResponse response = ProductsResponse.newBuilder()
                .addAllProducts(products.stream().map(this::toProto).toList())
                .setTotal(total)
                .setPage(request.getPage())
                .setSize(request.getSize())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getProductsByCategory(GetProductsByCategoryRequest request, StreamObserver<ProductsResponse> responseObserver) {
        List<Product> products = productService.findByCategoryId(request.getCategoryId());

        ProductsResponse response = ProductsResponse.newBuilder()
                .addAllProducts(products.stream().map(this::toProto).toList())
                .setTotal(products.size())
                .setPage(0)
                .setSize(products.size())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getProductsByPredefined(GetProductsByPredefinedRequest request, StreamObserver<ProductsResponse> responseObserver) {
        List<Product> products = productService.findByPredefined(request.getPredefined());

        ProductsResponse response = ProductsResponse.newBuilder()
                .addAllProducts(products.stream().map(this::toProto).toList())
                .setTotal(products.size())
                .setPage(0)
                .setSize(products.size())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getProductCount(Empty request, StreamObserver<Int64Value> responseObserver) {
        responseObserver.onNext(Int64Value.of(productService.count()));
        responseObserver.onCompleted();
    }

    private ProductResponse toProto(Product product) {
        return ProductResponse.newBuilder()
                .setId(product.id())
                .putAllLocatedNames(product.locatedNames())
                .putAllDescriptions(product.descriptions() != null ? product.descriptions() : Map.of())
                .setCategoryId(product.categoryId() != null ? product.categoryId() : 0L)
                .setIsPredefined(product.isPredefined() != null && product.isPredefined())
                .build();
    }

    @Override
    public void getProductReference(GetProductReferenceRequest request,
                                    StreamObserver<ProductReference> responseObserver) {
        Long productId = request.getId();
        Product product = productService.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        ProductReference response = ProductReference.newBuilder()
                .setId(product.id())
                .putAllLocatedNames(product.locatedNames())
                .putAllDescriptions(product.descriptions() != null ? product.descriptions() : Map.of())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}

