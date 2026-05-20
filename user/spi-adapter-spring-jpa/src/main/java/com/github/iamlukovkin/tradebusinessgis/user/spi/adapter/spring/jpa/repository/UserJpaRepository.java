package com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.UserEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUsername(String username);

    List<UserEntity> findAllByOrderByIdAsc(Pageable pageable);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}