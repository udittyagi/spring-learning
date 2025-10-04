package com.udit.springPagination.advice;

import com.udit.springPagination.exception.EmployeeNotFoundException;
import com.udit.springPagination.exception.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class EmployeeAdvice {
    @ExceptionHandler
    public ResponseEntity<ExceptionResponse> handleException(EmployeeNotFoundException exc) {
        ExceptionResponse respone = new ExceptionResponse();
        respone.setMessage(exc.getMessage());
        respone.setStatus(HttpStatus.NOT_FOUND.value());
        respone.setTimestamp(System.currentTimeMillis());

        return new ResponseEntity<>(respone, HttpStatus.NOT_FOUND);
    }
}
