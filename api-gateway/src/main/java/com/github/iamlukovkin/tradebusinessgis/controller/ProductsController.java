package com.github.iamlukovkin.tradebusinessgis.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.github.iamlukovkin.tradebusinessgis.model.ProductModel;
import com.github.iamlukovkin.tradebusinessgis.service.ProductService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "products", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Slf4j
public class ProductsController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductModel>> getAllProducts() {
        return ResponseEntity.ok(productService.getNotPredefinedProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductModel> getProductById(@PathVariable long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping("predefined")
    public ResponseEntity<List<ProductModel>> getPredefinedProducts() {
        return ResponseEntity.ok(productService.getPredefinedProducts());
    }
}