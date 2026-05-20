package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.rest.controller;

import com.github.iamlukovkin.tradebusinessgis.user.api.CartServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.shared.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartRestController {

    private final CartServicePort cartService;

    @PostMapping("/{userId}/add/{productId}")
    public ResponseEntity<CartItem> addToCart(
            @PathVariable("userId") Long userId,
            @PathVariable("productId") Long productId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cartService.addToCart(userId, productId));
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<Void> removeFromCart(
            @PathVariable("userId") Long userId,
            @PathVariable("productId") Long productId) {
        cartService.removeFromCart(userId, productId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<Void> clearCart(@PathVariable("userId") Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}