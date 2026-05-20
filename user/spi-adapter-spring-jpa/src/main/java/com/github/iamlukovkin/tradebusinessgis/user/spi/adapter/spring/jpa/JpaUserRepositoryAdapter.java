package com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa;

import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;
import com.github.iamlukovkin.tradebusinessgis.user.spi.UserRepositoryPort;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.UserEntity;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.mapper.UserMapper;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaUserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository jpaRepository;
    private final UserMapper mapper;

    @Override
    public AppUser save(AppUser user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<AppUser> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<AppUser> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        return jpaRepository.findByUsername(username).map(mapper::toDomain);
    }

    @Override
    public List<AppUser> findAll(int page, int size) {
        return jpaRepository.findAllByOrderByIdAsc(PageRequest.of(page, size))
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpaRepository.existsByUsername(username);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
}
