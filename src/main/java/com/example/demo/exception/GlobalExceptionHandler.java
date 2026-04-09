package com.example.demo.exception;

import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseBody
    public String handleResourceNotFound(ResourceNotFoundException ex) {
        return ex.getMessage();
    }
}