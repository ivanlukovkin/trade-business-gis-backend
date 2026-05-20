package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.rest.client;

import com.github.iamlukovkin.tradebusinessgis.user.api.CartServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;
import com.google.protobuf.Timestamp;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceClient implements CartServicePort {

    private final CartServiceGrpc.CartServiceBlockingStub stub;

    @Override
    public CartItem addToCart(Long userId, Long productId) {
        AddToCartRequest request = AddToCartRequest.newBuilder()
                .setUserId(userId)
                .setProductId(productId)
                .build();
        CartItemResponse response = stub.addToCart(request);
        return toDomain(response);
    }

    @Override
    public void removeFromCart(Long userId, Long productId) {
        RemoveFromCartRequest request = RemoveFromCartRequest.newBuilder()
                .setUserId(userId)
                .setProductId(productId)
                .build();
        var ignored = stub.removeFromCart(request);
    }

    @Override
    public List<CartItem> getCart(Long userId) {
        GetCartRequest request = GetCartRequest.newBuilder()
                .setUserId(userId)
                .setLocale("ru")
                .build();

        List<CartItem> items = new ArrayList<>();
        stub.getCart(request).forEachRemaining(response -> items.add(toDomain(response)));
        return items;
    }

    @Override
    public void clearCart(Long userId) {
        ClearCartRequest request = ClearCartRequest.newBuilder()
                .setUserId(userId)
                .build();
        var ignored = stub.clearCart(request);
    }

    @Override
    public java.util.Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId) {
        try {
            return getCart(userId).stream()
                    .filter(item -> item.productId().equals(productId))
                    .findFirst();
        } catch (Exception e) {
            return java.util.Optional.empty();
        }
    }

    @Override
    public boolean existsByUserIdAndProductId(Long userId, Long productId) {
        return findByUserIdAndProductId(userId, productId).isPresent();
    }

    private CartItem toDomain(CartItemResponse response) {
        return new CartItem(
                response.getProductId(),
                response.getUserId(),
                toOffsetDateTime(response.getCreatedAt()),
                toOffsetDateTime(response.getUpdatedAt())
        );
    }

    private OffsetDateTime toOffsetDateTime(Timestamp timestamp) {
        if (timestamp == null || (timestamp.getSeconds() == 0 && timestamp.getNanos() == 0)) {
            return null;
        }
        Instant instant = Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos());
        return OffsetDateTime.ofInstant(instant, ZoneId.systemDefault());
    }
}