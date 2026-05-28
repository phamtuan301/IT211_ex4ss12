package com.example.ex4ss12.exception;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // HANDLE STUDENT NOT FOUND
    @ExceptionHandler(
            StudentNotFoundException.class
    )
    public ResponseEntity<Map<String, Object>>
    handleStudentNotFoundException(
            StudentNotFoundException ex
    ) {

        Map<String, Object> response =
                new HashMap<>();

        response.put("error", ex.getMessage());

        response.put("status", 404);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    // HANDLE OTHER EXCEPTION
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>>
    handleGeneralException(Exception ex) {

        log.error(
                "Unexpected error occurred: {}",
                ex.getMessage()
        );

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "error",
                "Internal Server Error"
        );

        response.put("status", 500);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}
