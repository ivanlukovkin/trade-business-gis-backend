package com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.CartItemEntity;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.CartItemId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemJpaRepository extends JpaRepository<CartItemEntity, CartItemId> {
    List<CartItemEntity> findByUserId(Long userId);
    void deleteByUserIdAndProductId(Long userId, Long productId);
    void deleteAllByUserId(Long userId);
    boolean existsByUserIdAndProductId(Long userId, Long productId);
}
