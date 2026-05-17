package org.lkvkn.tradegis.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.lkvkn.tradegis.api.model.JwtAuthenticationResponse;
import org.lkvkn.tradegis.api.model.UserWebRequest;
import org.lkvkn.tradegis.api.model.LoginRequest;
import org.lkvkn.tradegis.api.service.AuthenticationService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping(value = "auth", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/sign-up")
    public ResponseEntity<JwtAuthenticationResponse> signUp(@RequestBody @Valid UserWebRequest request) {
        return ResponseEntity.ok(authenticationService.register(request));
    }

    @PostMapping("/sign-in")
    public ResponseEntity<JwtAuthenticationResponse> signIn(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(authenticationService.login(request));
    }
}