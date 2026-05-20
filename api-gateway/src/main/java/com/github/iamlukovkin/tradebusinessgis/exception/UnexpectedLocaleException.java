package com.github.iamlukovkin.tradebusinessgis.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.AuthenticationException;

@Getter
@Setter
public class UnexpectedLocaleException extends AuthenticationException {

    public UnexpectedLocaleException(String locale) {
        super(String.format("Locale %s is not supported.", locale));
    }
}
