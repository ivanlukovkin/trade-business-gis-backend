package com.github.iamlukovkin.tradebusinessgis.service.impl;

import lombok.RequiredArgsConstructor;
import com.github.iamlukovkin.tradebusinessgis.model.JwtAuthenticationResponse;
import com.github.iamlukovkin.tradebusinessgis.model.UserWebRequest;
import com.github.iamlukovkin.tradebusinessgis.model.UserWebResponse;
import com.github.iamlukovkin.tradebusinessgis.model.LoginRequest;
import com.github.iamlukovkin.tradebusinessgis.security.JwtService;
import com.github.iamlukovkin.tradebusinessgis.service.AuthenticationService;
import com.github.iamlukovkin.tradebusinessgis.service.UserService;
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
