package com.example.banking_project.advice;

import com.example.banking_project.exception.UnauthorizedException;
import com.example.banking_project.exception.UsernameAlreadyExistException;
import com.example.banking_project.response.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            errors.put(error.getDefaultMessage(), error.getDefaultMessage());
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(APIResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .error(errors)
                .build());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<APIResponse> handleNotFoundException(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(APIResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .error(ex.getMessage())
                .build());
    }

    @ExceptionHandler(UsernameAlreadyExistException.class)
    public ResponseEntity<APIResponse> handleNotFoundException(UsernameAlreadyExistException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(APIResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .error(ex.getMessage())
                .build());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<APIResponse> handleUnauthorizedException(UnauthorizedException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(APIResponse.builder()
                .status(HttpStatus.UNAUTHORIZED.value())
                .error(ex.getMessage())
                .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(APIResponse.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error(ex.getClass().getName() + ": " + ex.getMessage())
                .build());
    }
}
