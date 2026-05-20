package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.product.grpc.ProductReference;
import com.github.iamlukovkin.tradebusinessgis.user.api.CartServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;
import com.google.protobuf.Empty;
import com.google.protobuf.Timestamp;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class GrpcCartServiceAdapter extends CartServiceGrpc.CartServiceImplBase {

    private final CartServicePort cartService;
    private final ProductServiceClient productServiceClient;

    @Override
    public void addToCart(AddToCartRequest request, StreamObserver<CartItemResponse> responseObserver) {
        try {
            CartItem cartItem = cartService.addToCart(request.getUserId(), request.getProductId());

            CartItemResponse response = CartItemResponse.newBuilder()
                    .setProductId(cartItem.productId())
                    .setUserId(cartItem.userId())
                    .setCreatedAt(toProtoTimestamp(cartItem.createdAt()))
                    .setUpdatedAt(toProtoTimestamp(cartItem.updatedAt()))
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void removeFromCart(RemoveFromCartRequest request, StreamObserver<Empty> responseObserver) {
        try {
            cartService.removeFromCart(request.getUserId(), request.getProductId());
            responseObserver.onNext(Empty.getDefaultInstance());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void getCart(GetCartRequest request, StreamObserver<CartItemResponse> responseObserver) {
        try {
            List<CartItem> cartItems = cartService.getCart(request.getUserId());
            String locale = request.getLocale();

            for (CartItem item : cartItems) {
                ProductReference product = productServiceClient.getProductReference(item.productId(), locale);

                CartItemResponse response = CartItemResponse.newBuilder()
                        .setProductId(item.productId())
                        .setUserId(item.userId())
                        .setCreatedAt(toProtoTimestamp(item.createdAt()))
                        .setUpdatedAt(toProtoTimestamp(item.updatedAt()))
                        .setProduct(product)
                        .build();

                responseObserver.onNext(response);
            }

            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void clearCart(ClearCartRequest request, StreamObserver<Empty> responseObserver) {
        try {
            cartService.clearCart(request.getUserId());
            responseObserver.onNext(Empty.getDefaultInstance());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    private Timestamp toProtoTimestamp(OffsetDateTime dateTime) {
        if (dateTime == null) return null;
        Instant instant = dateTime.toInstant();
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}