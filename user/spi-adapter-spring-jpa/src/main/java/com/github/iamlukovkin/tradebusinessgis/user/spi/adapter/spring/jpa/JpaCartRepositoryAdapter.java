package com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa;

import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;
import com.github.iamlukovkin.tradebusinessgis.user.spi.CartRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.CartItemEntity;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.CartItemId;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.repository.CartItemJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaCartRepositoryAdapter implements CartRepositoryPort {

    private final CartItemJpaRepository jpaRepository;

    @Override
    public CartItem save(CartItem cartItem) {
        CartItemEntity entity = CartItemEntity.builder()
                .productId(cartItem.productId())
                .userId(cartItem.userId())
                .createdAt(cartItem.createdAt())
                .updatedAt(cartItem.updatedAt())
                .build();
        CartItemEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public void deleteByUserIdAndProductId(Long userId, Long productId) {
        jpaRepository.deleteByUserIdAndProductId(userId, productId);
    }

    @Override
    public List<CartItem> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAllByUserId(Long userId) {
        jpaRepository.deleteAllByUserId(userId);
    }

    @Override
    public Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId) {
        return jpaRepository.findById(new CartItemId(productId, userId))
                .map(this::toDomain);
    }

    @Override
    public boolean existsByUserIdAndProductId(Long userId, Long productId) {
        return jpaRepository.existsByUserIdAndProductId(userId, productId);
    }

    private CartItem toDomain(CartItemEntity entity) {
        return new CartItem(
                entity.getProductId(),
                entity.getUserId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}