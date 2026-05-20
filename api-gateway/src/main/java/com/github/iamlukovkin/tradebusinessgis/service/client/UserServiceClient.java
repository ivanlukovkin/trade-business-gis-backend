package com.github.iamlukovkin.tradebusinessgis.service.client;

import com.google.protobuf.StringValue;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import com.github.iamlukovkin.tradebusinessgis.model.UserWebRequest;
import com.github.iamlukovkin.tradebusinessgis.model.UserWebResponse;
import com.github.iamlukovkin.tradebusinessgis.model.ProductModel;
import com.github.iamlukovkin.tradebusinessgis.model.UserAuthModel;
import com.github.iamlukovkin.tradebusinessgis.service.UserService;
import org.lkvkn.tradegis.proto.user.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class UserServiceClient implements UserService, UserDetailsService {
    private final UserServiceGrpc.UserServiceBlockingStub stub;
    private final ProductServiceClient productServiceClient;

    private static @NonNull UserRequest getServiceRequest(UserWebRequest webRequest) {
        return UserRequest.newBuilder()
                .setEmail(webRequest.getEmail())
                .setPassword(webRequest.getPassword())
                .setUsername(webRequest.getUsername())
                .setFullName(webRequest.getFullName())
                .build();
    }

    private static UserWebResponse getWebResponse(UserResponse response) {
        return UserWebResponse.builder()
                .username(response.getUsername())
                .email(response.getEmail())
                .role(response.getRole())
                .id(response.getId())
                .createdAt(LocalDateTime.ofEpochSecond(
                        response.getCreatedAt().getSeconds(),
                        response.getCreatedAt().getNanos(),
                        ZoneOffset.UTC))
                .fullName(response.getFullName())
                .build();
    }

    @Override
    public UserWebResponse create(UserWebRequest webRequest) {
        return getWebResponse(stub.create(getServiceRequest(webRequest)));
    }

    @Override
    public UserWebResponse update(Long userId, UserWebRequest webRequest) {
        return getWebResponse(stub.update(UpdateRequest.newBuilder()
                .setId(userId)
                .setReference(getServiceRequest(webRequest))
                .build()));
    }

    @Override
    public UserWebResponse getCurrentUser() {
        UserDetails user = (UserDetails) Objects.requireNonNull(
                        SecurityContextHolder.getContext().getAuthentication())
                .getPrincipal();
        String username = Objects.requireNonNull(user).getUsername();
        return getWebResponse(stub.findByUsername(StringValue.of(username)));
    }

    @Override
    public List<ProductModel> getProductsOfUser() {
        UserWebResponse user = getCurrentUser();
        return StreamSupport.stream(
                Spliterators.spliteratorUnknownSize(
                        stub.getProductsOfUser(UserAuthDetailsRequest.newBuilder()
                                .setUsername(user.getUsername())
                                .build()),
                        Spliterator.DISTINCT),
                false)
                .map(productServiceClient::getResponse)
                .toList();
    }

    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        UserAuthDetailsRequest request = UserAuthDetailsRequest.newBuilder().setUsername(username).build();
        UserAuthDetailsResponse authDetails = stub.getAuthDetails(request);
        return UserAuthModel.builder()
                .username(authDetails.getUsername())
                .password(authDetails.getPassword())
                .build();
    }
}
