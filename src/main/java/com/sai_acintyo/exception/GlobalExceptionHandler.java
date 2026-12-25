package com.sai_acintyo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.sai_acintyo.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound(
            PaymentNotFoundException exception, WebRequest request) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(ApiResponse.failure(HttpStatus.NOT_FOUND.value(), exception.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadRequest(
            IllegalArgumentException exception) {

    	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
    			.body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), exception.getMessage()));
    	
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(
            MethodArgumentNotValidException exception) {
    	
    	Map<String,String> errors = new HashMap<>();
    	
    	for(FieldError fieldError : exception.getBindingResult().getFieldErrors()) {
    		
    		errors.putIfAbsent(fieldError.getField(), fieldError.getDefaultMessage());
    		
    	}
    	return ResponseEntity.badRequest().body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), exception.getMessage(), errors));
    }
    
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrity(
            DataIntegrityViolationException ex, WebRequest request) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
        					.body(ApiResponse.failure(
        							HttpStatus.CONFLICT.value(), 
        							"Database constraint violation. Check duplicate values or related records.", 
        							null
        							)
        						);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneral(
            Exception exception) {

    	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
    			.body(ApiResponse.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "An unexpected internal server error occurred"));
    }

}
