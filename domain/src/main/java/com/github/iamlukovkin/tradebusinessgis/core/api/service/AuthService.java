package com.github.iamlukovkin.tradebusinessgis.core.api.service;

import com.github.iamlukovkin.tradebusinessgis.core.api.dto.common.UserAuthDetails;
import com.github.iamlukovkin.tradebusinessgis.core.api.dto.request.AppUserCreateRequest;
import com.github.iamlukovkin.tradebusinessgis.core.api.dto.response.JwtAuthResponse;

public interface AuthService {
    JwtAuthResponse register(AppUserCreateRequest createRequest);
    JwtAuthResponse login(UserAuthDetails authDetails);
}
