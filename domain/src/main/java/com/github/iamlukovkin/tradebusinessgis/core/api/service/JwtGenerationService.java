package com.github.iamlukovkin.tradebusinessgis.core.api.service;

import com.github.iamlukovkin.tradebusinessgis.core.api.dto.common.UserAuthDetails;

public interface JwtGenerationService {
    String extractUsername(String token);
    String generateToken(UserAuthDetails userDetails);
    Boolean isTokenValid(String token, UserAuthDetails userDetails);
}
