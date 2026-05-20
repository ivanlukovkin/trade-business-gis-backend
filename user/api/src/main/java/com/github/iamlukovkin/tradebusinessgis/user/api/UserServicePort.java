package com.github.iamlukovkin.tradebusinessgis.user.api;

import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.util.List;
import java.util.Optional;

public interface UserServicePort {

    AppUser create(@Valid AppUser user);

    AppUser update(@Positive Long id, @Valid AppUser user);

    void delete(@Positive Long id);

    Optional<AppUser> findById(@Positive Long id);

    Optional<AppUser> findByEmail(@NotBlank String email);

    Optional<AppUser> findByUsername(@NotBlank String username);

    List<AppUser> findAll(int page, int size);

    boolean existsByEmail(@NotBlank String email);

    boolean existsByUsername(@NotBlank String username);

    long count();
}