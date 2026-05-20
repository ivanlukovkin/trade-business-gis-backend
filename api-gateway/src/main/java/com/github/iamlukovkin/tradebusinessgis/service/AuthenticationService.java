package com.github.iamlukovkin.tradebusinessgis.service;

import com.github.iamlukovkin.tradebusinessgis.model.JwtAuthenticationResponse;
import com.github.iamlukovkin.tradebusinessgis.model.UserWebRequest;
import com.github.iamlukovkin.tradebusinessgis.model.LoginRequest;

public interface AuthenticationService {
    JwtAuthenticationResponse register(UserWebRequest request);
    JwtAuthenticationResponse login(LoginRequest request);
}
