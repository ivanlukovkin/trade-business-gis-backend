package com.github.iamlukovkin.tradebusinessgis.user.spi;

import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {

    AppUser save(AppUser user);

    Optional<AppUser> findById(Long id);

    Optional<AppUser> findByEmail(String email);

    Optional<AppUser> findByUsername(String username);

    List<AppUser> findAll(int page, int size);

    void deleteById(Long id);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    long count();

    boolean existsById(Long id);
}