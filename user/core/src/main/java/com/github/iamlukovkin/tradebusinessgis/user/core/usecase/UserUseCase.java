package com.github.iamlukovkin.tradebusinessgis.user.core.usecase;

import com.github.iamlukovkin.tradebusinessgis.user.api.UserServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;
import com.github.iamlukovkin.tradebusinessgis.user.spi.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class UserUseCase implements UserServicePort {

    private final UserRepositoryPort repository;

    @Override
    public AppUser create(AppUser user) {
        validateEmailUniqueness(user.email());
        validateUsernameUniqueness(user.username());

        AppUser newUser = new AppUser(
                null,
                user.email(),
                user.username(),
                user.password(),
                user.fullName(),
                user.role(),
                null,
                null
        );

        return repository.save(newUser);
    }

    @Override
    public AppUser update(Long id, AppUser user) {
        AppUser existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        AppUser updatedUser = new AppUser(
                id,
                StringUtils.isNotBlank(user.email()) ? user.email() : existing.email(),
                StringUtils.isNotBlank(user.username()) ? user.username() : existing.username(),
                StringUtils.isNotBlank(user.password()) ? user.password() : existing.password(),
                StringUtils.isNotBlank(user.fullName()) ? user.fullName() : existing.fullName(),
                user.role() != null ? user.role() : existing.role(),
                existing.createdAt(),
                null
        );

        if (!updatedUser.email().equals(existing.email())) {
            validateEmailUniqueness(updatedUser.email());
        }

        if (!updatedUser.username().equals(existing.username())) {
            validateUsernameUniqueness(updatedUser.username());
        }

        return repository.save(updatedUser);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Optional<AppUser> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<AppUser> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public List<AppUser> findAll(int page, int size) {
        return repository.findAll(page, size);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public long count() {
        return repository.count();
    }

    private void validateEmailUniqueness(String email) {
        if (repository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }
    }

    private void validateUsernameUniqueness(String username) {
        if (repository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists: " + username);
        }
    }
}