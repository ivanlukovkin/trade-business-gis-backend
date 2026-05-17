package org.lkvkn.tradegis.api.service;

import org.lkvkn.tradegis.api.model.JwtAuthenticationResponse;
import org.lkvkn.tradegis.api.model.UserWebRequest;
import org.lkvkn.tradegis.api.model.LoginRequest;

public interface AuthenticationService {
    JwtAuthenticationResponse register(UserWebRequest request);
    JwtAuthenticationResponse login(LoginRequest request);
}
