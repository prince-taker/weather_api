package com.prince.weather_api.Exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(VCApiException.class)
    public ResponseEntity<ApiError> handleVCApiException(VCApiException ex)
    {
        int statusCode = ex.getStatusCode();
        final ApiError error = new ApiError(ex.getMessage(), statusCode);
        return ResponseEntity.status(statusCode).body(error);
    }
}
