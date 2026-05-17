package org.lkvkn.tradegis.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.lkvkn.tradegis.api.model.UserWebRequest;
import org.lkvkn.tradegis.api.model.UserWebResponse;
import org.lkvkn.tradegis.api.model.ProductModel;
import org.lkvkn.tradegis.api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("user")
@SecurityRequirement(name = "bearerAuth")
public class UsersController {

    private final UserService service;

    @GetMapping
    public ResponseEntity<UserWebResponse> getUserDetails() {
        return ResponseEntity.ok(service.getCurrentUser());
    }

    @PutMapping
    public ResponseEntity<UserWebResponse> updateUser(@Valid @RequestBody UserWebRequest userDto) {
        var currentUser = service.getCurrentUser();
        UserWebResponse updatedUser = service.update(currentUser.getId(), userDto);
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductModel>> getProductsOfUser() {
        return ResponseEntity.ok(service.getProductsOfUser());
    }
}