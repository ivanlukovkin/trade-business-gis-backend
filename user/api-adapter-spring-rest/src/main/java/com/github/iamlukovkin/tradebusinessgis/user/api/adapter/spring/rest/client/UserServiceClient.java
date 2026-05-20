package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.rest.client;

import com.github.iamlukovkin.tradebusinessgis.user.api.UserServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;
import com.google.protobuf.Empty;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceClient implements UserServicePort {

    private final UserServiceGrpc.UserServiceBlockingStub stub;

    private AppUser toDomain(UserResponse response) {
        return new AppUser(
                response.getId(),
                response.getEmail(),
                response.getUsername(),
                null,
                response.getFullName(),
                AppUser.Role.valueOf(response.getRole().name()),
                toOffsetDateTime(response.getCreatedAt()),
                toOffsetDateTime(response.getUpdatedAt())
        );
    }

    private OffsetDateTime toOffsetDateTime(com.google.protobuf.Timestamp timestamp) {
        if (timestamp == null || (timestamp.getSeconds() == 0 && timestamp.getNanos() == 0)) {
            return null;
        }
        Instant instant = Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos());
        return OffsetDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

    @Override
    public AppUser create(AppUser user) {
        UserRequest request = UserRequest.newBuilder()
                .setEmail(user.email())
                .setUsername(user.username())
                .setPassword(user.password())
                .setFullName(user.fullName() != null ? user.fullName() : "")
                .setRole(UserRole.valueOf(user.role().name()))
                .build();
        return toDomain(stub.createUser(request));
    }

    @Override
    public AppUser update(Long id, AppUser user) {
        UserRequest request = UserRequest.newBuilder()
                .setId(id)
                .setEmail(user.email())
                .setUsername(user.username())
                .setPassword(user.password())
                .setFullName(user.fullName() != null ? user.fullName() : "")
                .setRole(UserRole.valueOf(user.role().name()))
                .build();
        return toDomain(stub.updateUser(request));
    }

    @Override
    public void delete(Long id) {
        var ignored = stub.deleteUser(DeleteUserRequest.newBuilder().setId(id).build());
    }

    @Override
    public Optional<AppUser> findById(Long id) {
        try {
            return Optional.of(toDomain(stub.getUser(GetUserRequest.newBuilder().setId(id).build())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<AppUser> findByEmail(String email) {
        try {
            return Optional.of(toDomain(stub.getUserByEmail(GetUserByEmailRequest.newBuilder().setEmail(email).build())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        try {
            return Optional.of(toDomain(stub.getUserByUsername(GetUserByUsernameRequest.newBuilder().setUsername(username).build())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<AppUser> findAll(int page, int size) {
        UsersResponse response = stub.getAllUsers(GetAllUsersRequest.newBuilder()
                .setPage(page)
                .setSize(size)
                .build());
        return response.getUsersList().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByEmail(String email) {
        return stub.checkExists(ExistsRequest.newBuilder().setEmail(email).build()).getEmailExists();
    }

    @Override
    public boolean existsByUsername(String username) {
        return stub.checkExists(ExistsRequest.newBuilder().setUsername(username).build()).getUsernameExists();
    }

    @Override
    public long count() {
        return stub.getCount(Empty.getDefaultInstance()).getCount();
    }
}