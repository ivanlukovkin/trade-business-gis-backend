package com.github.iamlukovkin.tradebusinessgis.user.spi;

import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartRepositoryPort {
    CartItem save(CartItem cartItem);
    void deleteByUserIdAndProductId(Long userId, Long productId);
    List<CartItem> findByUserId(Long userId);
    void deleteAllByUserId(Long userId);
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);
    boolean existsByUserIdAndProductId(Long userId, Long productId);
}