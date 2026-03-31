package com.ecom.orders.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecom.orders.model.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final String VERSION = "v1";

	// Handle business exceptions
	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<APIResponse<Object>> handleBusinessException(BusinessException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(APIResponse.failure(ex.getErrorcode() + ": " + ex.getMessage(), VERSION));
	}

	// Handle validation errors
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<APIResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {
		String errors = ex.getBindingResult().getFieldErrors().stream()
				.map(e -> e.getField() + ": " + e.getDefaultMessage()).collect(Collectors.joining(", "));

		return ResponseEntity.badRequest().body(APIResponse.failure(errors, VERSION));
	}

	// Handle all other exceptions
	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIResponse<Object>> handleGenericException(Exception ex) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(APIResponse.failure(ex.getMessage(), VERSION));
	}
}
