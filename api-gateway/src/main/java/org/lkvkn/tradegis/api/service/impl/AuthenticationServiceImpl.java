package org.lkvkn.tradegis.api.service.impl;

import lombok.RequiredArgsConstructor;
import org.lkvkn.tradegis.api.model.JwtAuthenticationResponse;
import org.lkvkn.tradegis.api.model.UserWebRequest;
import org.lkvkn.tradegis.api.model.UserWebResponse;
import org.lkvkn.tradegis.api.model.LoginRequest;
import org.lkvkn.tradegis.api.security.JwtService;
import org.lkvkn.tradegis.api.service.AuthenticationService;
import org.lkvkn.tradegis.api.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserService userService;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public JwtAuthenticationResponse register(UserWebRequest request) {
        UserWebResponse newUser = userService.create(request);
        String jwt = jwtService.generateToken((UserDetails) newUser);
        return new JwtAuthenticationResponse(jwt);
    }

    @Override
    public JwtAuthenticationResponse login(LoginRequest request) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                request.getUsername(), request.getPassword());
        authenticationManager.authenticate(token);
        UserDetails user = userDetailsService.loadUserByUsername(request.getUsername());
        String jwt = jwtService.generateToken(user);
        return new JwtAuthenticationResponse(jwt);
    }

}
