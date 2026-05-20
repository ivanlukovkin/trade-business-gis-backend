package com.github.iamlukovkin.tradebusinessgis.user.api;

import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartServicePort {
    CartItem addToCart(Long userId, Long productId);
    void removeFromCart(Long userId, Long productId);
    List<CartItem> getCart(Long userId);
    void clearCart(Long userId);
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);
    boolean existsByUserIdAndProductId(Long userId, Long productId);
}
