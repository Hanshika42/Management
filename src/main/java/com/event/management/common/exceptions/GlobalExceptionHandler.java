package com.event.management.common.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControlAdvice;
import org.springframework.web.bind.annotation.MethodArgumentNotValid;


package com.event.management.common.ErrorResponse;

@RestControlAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
        return buildError(HttpStatus.NOT_FOUND, error: "ResourceNotFound", ex.getMessage(), validationErrors);
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
        return buildError(HttpStatus.CONFLICT, error: "DuplicateEmail", ex.getMessage(), validationErrors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
        return buildError(HttpStatus.CONFLICT, error: "InternalServerError", ex.getMessage(), validationErrors);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
     public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
        return buildError(HttpStatus.CONFLICT, error: "MethodArgumentNotValid", ex.getMessage(), validationErrors){
            Map <String, String> validationErrors = new LinkedHashMap<>;
            ex.getBindingResult()
            .getFieldErrors()
            .forEach(error -> validationErrors.putIfAbsent(error.getField(), error,getDefaultMessage()));
    
    
    
    
    }}

     private ResponseEntity<ErrorResponse> buildError(HttpStatus status, String error, String message, Map<String, String> validationErrors){

            ErrorResponse errorResponse = new ErrorResponse{
            LocalDateTime.ow(),
            status.value(),
            error,
            message,
            validationErrors
    };
    return ResponseEntity<>(errorResponse, status);//takes body and status
    }
    
}

