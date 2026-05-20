package com.github.iamlukovkin.tradebusinessgis.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.AuthenticationException;

@Getter
@Setter
public class UserAlreadyExistsException extends AuthenticationException {

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
