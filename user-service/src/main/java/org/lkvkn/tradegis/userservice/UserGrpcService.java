package org.lkvkn.tradegis.userservice;

import com.google.protobuf.Int64Value;
import com.google.protobuf.StringValue;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.lkvkn.tradegis.grpc.util.TimestampMapper;
import org.lkvkn.tradegis.proto.product.ProductResponse;
import org.lkvkn.tradegis.proto.user.*;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class UserGrpcService extends UserServiceGrpc.UserServiceImplBase {

    private final AppUserService userService;
    private final TimestampMapper timestampMapper;

    private final ProductServiceClient productServiceClient;

    @Override
    public void findById(Int64Value request, StreamObserver<UserResponse> responseObserver) {
        responseObserver.onNext(mapResponseFromEntity(userService.findById(request.getValue())));
        responseObserver.onCompleted();
    }

    @Override
    public void create(UserRequest request, StreamObserver<UserResponse> responseObserver) {
        responseObserver.onNext(mapResponseFromEntity(userService.create(mapEntityFromRequest(request))));
        responseObserver.onCompleted();
    }

    @Override
    public void update(UpdateRequest request, StreamObserver<UserResponse> responseObserver) {
        responseObserver.onNext(mapResponseFromEntity(userService.update(
                request.getId(),
                mapEntityFromRequest(request.getReference()))));
        responseObserver.onCompleted();
    }

    @Override
    public void findByUsername(StringValue request, StreamObserver<UserResponse> responseObserver) {
        responseObserver.onNext(mapResponseFromEntity(userService.findByUsername(request.getValue())));
        responseObserver.onCompleted();
    }

    @Override
    public void getAuthDetails(UserAuthDetailsRequest request,
                               StreamObserver<UserAuthDetailsResponse> responseObserver) {
        AppUser found = userService.findByUsername(request.getUsername());
        responseObserver.onNext(UserAuthDetailsResponse.newBuilder()
                .setUsername(found.getUsername())
                .setPassword(found.getPassword())
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getProductsOfUser(UserAuthDetailsRequest request, StreamObserver<ProductResponse> responseObserver) {
        AppUser user = userService.findByUsername(request.getUsername());
        productServiceClient.findProductsByIds(userService.getProductsOfUser(user))
                .forEachRemaining(responseObserver::onNext);
        responseObserver.onCompleted();

    }

    private UserResponse mapResponseFromEntity(AppUser entity) {
        return UserResponse.newBuilder()
                .setId(entity.getId())
                .setUsername(entity.getUsername())
                .setEmail(entity.getEmail())
                .setCreatedAt(timestampMapper.apply(entity.getCreatedAt()))
                .setUpdatedAt(timestampMapper.apply(entity.getUpdatedAt()))
                .setFullName(entity.getFullName())
                .setRole(entity.getRole().getName())
                .build();
    }

    private AppUser mapEntityFromRequest(UserRequest request) {
        return AppUser.builder()
                .email(request.getEmail())
                .username(request.getUsername())
                .password(request.getPassword())
                .fullName(request.getFullName())
                .build();
    }
}
