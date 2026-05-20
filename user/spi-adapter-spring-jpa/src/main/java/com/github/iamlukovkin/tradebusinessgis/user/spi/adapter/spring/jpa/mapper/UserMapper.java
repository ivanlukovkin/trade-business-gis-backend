package com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.mapper;

import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;
import com.github.iamlukovkin.tradebusinessgis.user.spi.adapter.spring.jpa.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public AppUser toDomain(UserEntity entity) {
        if (entity == null) return null;

        return new AppUser(
                entity.getId(),
                entity.getEmail(),
                entity.getUsername(),
                entity.getPassword(),
                entity.getFullName(),
                AppUser.Role.valueOf(entity.getRole().name()),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public UserEntity toEntity(AppUser domain) {
        if (domain == null) return null;

        return UserEntity.builder()
                .id(domain.id())
                .email(domain.email())
                .username(domain.username())
                .password(domain.password())
                .fullName(domain.fullName())
                .role(UserEntity.Role.valueOf(domain.role().name()))
                .build();
    }
}