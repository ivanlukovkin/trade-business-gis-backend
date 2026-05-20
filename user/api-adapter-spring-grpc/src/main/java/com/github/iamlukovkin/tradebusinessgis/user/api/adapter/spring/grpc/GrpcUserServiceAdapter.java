package com.github.iamlukovkin.tradebusinessgis.user.api.adapter.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.user.api.UserServicePort;
import com.github.iamlukovkin.tradebusinessgis.user.grpc.*;
import com.github.iamlukovkin.tradebusinessgis.user.shared.AppUser;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.time.Instant;
import java.time.OffsetDateTime;

@GrpcService
@RequiredArgsConstructor
public class GrpcUserServiceAdapter extends UserServiceGrpc.UserServiceImplBase {

    private final UserServicePort userService;

    @Override
    public void createUser(UserRequest request, StreamObserver<UserResponse> responseObserver) {
        AppUser user = new AppUser(
                null,
                request.getEmail(),
                request.getUsername(),
                request.getPassword(),
                request.getFullName(),
                AppUser.Role.valueOf(request.getRole().name()),
                null,
                null
        );

        AppUser created = userService.create(user);
        responseObserver.onNext(toProto(created));
        responseObserver.onCompleted();
    }

    @Override
    public void updateUser(UserRequest request, StreamObserver<UserResponse> responseObserver) {
        AppUser user = new AppUser(
                null,
                request.getEmail(),
                request.getUsername(),
                request.getPassword(),
                request.getFullName(),
                AppUser.Role.valueOf(request.getRole().name()),
                null,
                null
        );

        AppUser updated = userService.update(request.getId(), user);
        responseObserver.onNext(toProto(updated));
        responseObserver.onCompleted();
    }

    @Override
    public void deleteUser(DeleteUserRequest request, StreamObserver<com.google.protobuf.Empty> responseObserver) {
        userService.delete(request.getId());
        responseObserver.onNext(com.google.protobuf.Empty.getDefaultInstance());
        responseObserver.onCompleted();
    }

    @Override
    public void getUser(GetUserRequest request, StreamObserver<UserResponse> responseObserver) {
        userService.findById(request.getId())
                .ifPresent(user -> responseObserver.onNext(toProto(user)));
        responseObserver.onCompleted();
    }

    @Override
    public void getUserByEmail(GetUserByEmailRequest request, StreamObserver<UserResponse> responseObserver) {
        userService.findByEmail(request.getEmail())
                .ifPresent(user -> responseObserver.onNext(toProto(user)));
        responseObserver.onCompleted();
    }

    @Override
    public void getUserByUsername(GetUserByUsernameRequest request, StreamObserver<UserResponse> responseObserver) {
        userService.findByUsername(request.getUsername())
                .ifPresent(user -> responseObserver.onNext(toProto(user)));
        responseObserver.onCompleted();
    }

    @Override
    public void getAllUsers(GetAllUsersRequest request, StreamObserver<UsersResponse> responseObserver) {
        int page = request.getPage();
        int size = request.getSize();

        var users = userService.findAll(page, size);
        long total = userService.count();

        UsersResponse response = UsersResponse.newBuilder()
                .addAllUsers(users.stream().map(this::toProto).toList())
                .setTotal(total)
                .setPage(page)
                .setSize(size)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void checkExists(ExistsRequest request, StreamObserver<ExistsResponse> responseObserver) {
        ExistsResponse response = ExistsResponse.newBuilder()
                .setEmailExists(userService.existsByEmail(request.getEmail()))
                .setUsernameExists(userService.existsByUsername(request.getUsername()))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getCount(com.google.protobuf.Empty request, StreamObserver<CountResponse> responseObserver) {
        CountResponse response = CountResponse.newBuilder()
                .setCount(userService.count())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    private UserResponse toProto(AppUser user) {
        UserResponse.Builder builder = UserResponse.newBuilder()
                .setId(user.id())
                .setEmail(user.email())
                .setUsername(user.username())
                .setFullName(user.fullName() != null ? user.fullName() : "")
                .setRole(UserRole.valueOf(user.role().name()));

        if (user.createdAt() != null) {
            builder.setCreatedAt(toProtoTimestamp(user.createdAt()));
        }
        if (user.updatedAt() != null) {
            builder.setUpdatedAt(toProtoTimestamp(user.updatedAt()));
        }

        return builder.build();
    }

    private com.google.protobuf.Timestamp toProtoTimestamp(OffsetDateTime dateTime) {
        Instant instant = dateTime.toInstant();
        return com.google.protobuf.Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}
