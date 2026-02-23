package com.javaweb.controlleradvice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.javaweb.model.ErrorResonseDTO;

import customexception.FielRequiredException;
@ControllerAdvice
public class ControllerAdvisor {
	@ExceptionHandler(ArithmeticException.class)
	public ResponseEntity<Object> handleArithmeticException(ArithmeticException ex, WebRequest request){
		ErrorResonseDTO errorResonseDTO = new ErrorResonseDTO();
		errorResonseDTO.setError(ex.getMessage());
		List<String> details = new ArrayList<>();
		details.add("Khong chia duoc cho 0 dau bro");
		errorResonseDTO.setDetails(details);
		return new ResponseEntity<>(errorResonseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(FielRequiredException.class)
	public ResponseEntity<Object> handleFielRequiredException(FielRequiredException ex, WebRequest request){
		ErrorResonseDTO errorResonseDTO = new ErrorResonseDTO();
		errorResonseDTO.setError(ex.getMessage());
		List<String> details = new ArrayList<>();
		details.add("Kiem tra lai ten hoac so dien thoai");
		errorResonseDTO.setDetails(details);
		return new ResponseEntity<>(errorResonseDTO, HttpStatus.BAD_GATEWAY);
	}
}
