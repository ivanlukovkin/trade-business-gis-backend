package com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductCategoryServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;
import com.google.protobuf.Empty;
import com.google.protobuf.Int64Value;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class GrpcProductCategoryServiceAdapter extends ProductCategoryServiceGrpc.ProductCategoryServiceImplBase {

    private final ProductCategoryServicePort categoryService;

    @Override
    public void createCategory(ProductCategoryRequest request, StreamObserver<ProductCategoryResponse> responseObserver) {
        ProductCategory category = ProductCategory.builder()
                .id(null)
                .locatedNames(request.getLocatedNamesMap())
                .parentId(request.hasParentId() ? request.getParentId() : null)
                .build();

        ProductCategory created = categoryService.create(category);
        responseObserver.onNext(toProto(created));
        responseObserver.onCompleted();
    }

    @Override
    public void updateCategory(ProductCategoryRequest request, StreamObserver<ProductCategoryResponse> responseObserver) {
        ProductCategory category = ProductCategory.builder()
                .id(null)
                .locatedNames(request.getLocatedNamesMap())
                .parentId(request.hasParentId() ? request.getParentId() : null)
                .build();

        ProductCategory updated = categoryService.update(request.getId(), category);
        responseObserver.onNext(toProto(updated));
        responseObserver.onCompleted();
    }

    @Override
    public void deleteCategory(DeleteProductCategoryRequest request, StreamObserver<Empty> responseObserver) {
        categoryService.delete(request.getId());
        responseObserver.onNext(Empty.getDefaultInstance());
        responseObserver.onCompleted();
    }

    @Override
    public void getCategory(GetProductCategoryRequest request, StreamObserver<ProductCategoryResponse> responseObserver) {
        categoryService.findById(request.getId())
                .ifPresent(category -> responseObserver.onNext(toProto(category)));
        responseObserver.onCompleted();
    }

    @Override
    public void getAllCategories(GetAllProductCategoriesRequest request, StreamObserver<ProductCategoriesResponse> responseObserver) {
        List<ProductCategory> categories = categoryService.findAll(request.getPage(), request.getSize());
        long total = categoryService.count();

        ProductCategoriesResponse response = ProductCategoriesResponse.newBuilder()
                .addAllCategories(categories.stream().map(this::toProto).toList())
                .setTotal(total)
                .setPage(request.getPage())
                .setSize(request.getSize())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getChildrenCategories(GetChildrenCategoriesRequest request, StreamObserver<ProductCategoriesResponse> responseObserver) {
        List<ProductCategory> categories = categoryService.findChildren(request.getParentId());

        ProductCategoriesResponse response = ProductCategoriesResponse.newBuilder()
                .addAllCategories(categories.stream().map(this::toProto).toList())
                .setTotal(categories.size())
                .setPage(0)
                .setSize(categories.size())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getCategoryCount(Empty request, StreamObserver<Int64Value> responseObserver) {
        responseObserver.onNext(Int64Value.of(categoryService.count()));
        responseObserver.onCompleted();
    }

    private ProductCategoryResponse toProto(ProductCategory category) {
        ProductCategoryResponse.Builder builder = ProductCategoryResponse.newBuilder()
                .setId(category.id())
                .putAllLocatedNames(category.locatedNames());

        if (category.parentId() != null) {
            builder.setParentId(category.parentId());
        }

        return builder.build();
    }
}
