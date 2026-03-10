package com.devsoftec.jaap.shared.infrastructure.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.devsoftec.jaap.shared.domain.DomainError;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DomainError.class)
	public ResponseEntity<Map<String, String>> handleDomainError(DomainError ex) {
		Map<String, String> response = new HashMap<>();
		response.put("error", ex.getMessage());
		response.put("code", ex.errorCode());
		return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_ENTITY);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, String>> handleGeneralException(Exception ex) {
		Map<String, String> response = new HashMap<>();
		response.put("error", "Internal server error: " + ex.getMessage());
		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
