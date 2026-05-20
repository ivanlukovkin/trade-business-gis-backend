package com.github.iamlukovkin.tradebusinessgis.handler;

import com.github.iamlukovkin.tradebusinessgis.dto.factory.ResponseFactory;
import com.github.iamlukovkin.tradebusinessgis.exception.UserAlreadyExistsException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(Exception.class)
    private ResponseEntity<ErrorResponse> handleException(Exception e) {
        String message = "Unprocessed exception";
        log.error("{}", message, e);
        return ResponseFactory.error(HttpStatus.INTERNAL_SERVER_ERROR, message, e);
    }

    @ExceptionHandler(RuntimeException.class)
    private ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException e) {
        String message = "Runtime exception";
        log.error("{}", message, e);
        return ResponseFactory.error(HttpStatus.INTERNAL_SERVER_ERROR, message, e);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class})
    private ResponseEntity<ErrorResponse> handleValidationException(Exception e) {
        String message = "Invalid request";
        log.error("{}", message, e);
        return ResponseFactory.error(HttpStatus.BAD_REQUEST, message, e);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    private ResponseEntity<ErrorResponse> handlConflictException(UserAlreadyExistsException e) {
        String message = "Request conflict with the current state of the target resource";
        log.error("{}", message, e);
        return ResponseFactory.error(HttpStatus.CONFLICT, message, e);
    }

    @ExceptionHandler({EntityNotFoundException.class, UsernameNotFoundException.class})
    private ResponseEntity<ErrorResponse> handleEntityNotFoundException(EntityNotFoundException e) {
        String message = "Entity was not found";
        log.error("{}", message, e);
        return ResponseFactory.error(HttpStatus.NOT_FOUND, message, e);
    }

    @ExceptionHandler(InvalidDataAccessResourceUsageException.class)
    private ResponseEntity<ErrorResponse> handleInvalidDataAccessResourceUsageException(InvalidDataAccessResourceUsageException e) {
        String message = "Invalid database query";
        log.error("Database query error: {}", e.getMessage(), e);
        return ResponseFactory.error(HttpStatus.INTERNAL_SERVER_ERROR, message, e);
    }

    @ExceptionHandler(DataAccessException.class)
    private ResponseEntity<ErrorResponse> handleDataAccessException(DataAccessException e) {
        String message = "Database access error";
        log.error("Database access error: {}", e.getMessage(), e);
        return ResponseFactory.error(HttpStatus.INTERNAL_SERVER_ERROR, message, e);
    }
}
