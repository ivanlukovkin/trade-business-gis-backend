package com.github.iamlukovkin.tradebusinessgis.user.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.user.api.CartServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;
import com.github.iamlukovkin.tradebusinessgis.user.spi.CartRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class CartUseCase implements CartServicePort {

    private final CartRepositoryPort repository;

    @Override
    public CartItem addToCart(Long userId, Long productId) {
        if (repository.existsByUserIdAndProductId(userId, productId)) {
            throw new RuntimeException("Product already in cart");
        }

        CartItem cartItem = new CartItem(
                productId,
                userId,
                OffsetDateTime.now(),
                OffsetDateTime.now()
        );

        return repository.save(cartItem);
    }

    @Override
    public void removeFromCart(Long userId, Long productId) {
        if (!repository.existsByUserIdAndProductId(userId, productId)) {
            throw new RuntimeException("Product not found in cart");
        }
        repository.deleteByUserIdAndProductId(userId, productId);
    }

    @Override
    public List<CartItem> getCart(Long userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public void clearCart(Long userId) {
        repository.deleteAllByUserId(userId);
    }

    @Override
    public Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId) {
        return repository.findByUserIdAndProductId(userId, productId);
    }

    @Override
    public boolean existsByUserIdAndProductId(Long userId, Long productId) {
        return repository.existsByUserIdAndProductId(userId, productId);
    }
}