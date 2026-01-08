package com.example.myProject.Exception;

import com.example.myProject.Models.APIError;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

// Global exception handler for REST controllers.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle NotFoundException and return HTTP 404 with APIError body.
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<APIError> handleNotFound(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new APIError(404, ex.getMessage()));
    }

    // Handle ConflictException and return HTTP 409 with APIError body.
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<APIError> handleConflict(ConflictException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new APIError(409, ex.getMessage()));
    }
}
