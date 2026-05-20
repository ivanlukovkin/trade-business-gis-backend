package com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemId implements Serializable {
    private Long productId;
    private Long userId;
}
