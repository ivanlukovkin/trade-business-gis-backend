package com.github.iamlukovkin.tradebusinessgis.product.api.adapter.spring.rest.controller;

import com.github.iamlukovkin.tradebusinessgis.product.api.ProductCategoryServicePort;
import com.github.iamlukovkin.tradebusinessgis.product.shared.ProductCategory;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-categories")
@RequiredArgsConstructor
public class ProductCategoryRestController {

    private final ProductCategoryServicePort categoryService;

    @PostMapping
    public ResponseEntity<ProductCategory> createCategory(@RequestBody ProductCategory category) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.create(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductCategory> updateCategory(@PathVariable("id") Long id, @RequestBody ProductCategory category) {
        return ResponseEntity.ok(categoryService.update(id, category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductCategory> getCategoryById(@PathVariable("id") Long id) {
        return categoryService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-code")
    public ResponseEntity<ProductCategory> getCategoryByCode(@RequestParam("code") String code) {
        return categoryService.findByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ProductCategory>> getAllCategories(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size) {
        return ResponseEntity.ok(categoryService.findAll(page, size));
    }

    @GetMapping("/root")
    public ResponseEntity<List<ProductCategory>> getRootCategories() {
        return ResponseEntity.ok(categoryService.findRootCategories());
    }

    @GetMapping("/{parentId}/children")
    public ResponseEntity<List<ProductCategory>> getChildrenCategories(@PathVariable("parentId") Long parentId) {
        return ResponseEntity.ok(categoryService.findChildren(parentId));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getCount() {
        return ResponseEntity.ok(categoryService.count());
    }
}
