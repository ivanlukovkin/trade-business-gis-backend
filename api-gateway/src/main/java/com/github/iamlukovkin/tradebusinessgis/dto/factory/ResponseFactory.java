package com.github.iamlukovkin.tradebusinessgis.dto.factory;

import com.github.iamlukovkin.tradebusinessgis.handler.ErrorResponse;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public final class ResponseFactory {

    private ResponseFactory() {
    }

    public static ResponseEntity<ErrorResponse> error(HttpStatus status, String message, Exception e) {
        String safeCause = getSafeCauseMessage(e);
        return new ResponseEntity<>(
                new ErrorResponse(status.value(), message, e.getClass().getSimpleName(), safeCause), status);
    }
    
    private static String getSafeCauseMessage(Exception e) {
        if (e instanceof InvalidDataAccessResourceUsageException) return "Database query error";
        if (e instanceof DataAccessException) return "Database access error";
        String message = e.getMessage();
        if (message != null && !containsTechnicalDetails(message)) return message;
        return "Internal server error";
    }
    
    private static boolean containsTechnicalDetails(String message) {
        String lowerMessage = message.toLowerCase();
        return lowerMessage.contains("jdbc") ||
               lowerMessage.contains("sql") ||
               lowerMessage.contains("hibernate") ||
               lowerMessage.contains("postgresql") ||
               lowerMessage.contains("column") ||
               lowerMessage.contains("table") ||
               lowerMessage.contains("database") ||
               lowerMessage.contains("connection") ||
               lowerMessage.contains("position:");
    }
}
