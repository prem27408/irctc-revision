package com.substring.irctc.irctc_backend_revision.exceptions;

import com.substring.irctc.irctc_backend_revision.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse> handleNoSuchElementException(NoSuchElementException exception){
        ErrorResponse response=
                new ErrorResponse("train not found !!"+exception.getMessage(),"404",false);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> ResourceNotFoundException(ResourceNotFoundException exception){
        ErrorResponse response=
                new ErrorResponse("train not found !!"+exception.getMessage(),"404",false);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    //handle methodArgumentNotValidException
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){

        Map<String,String> errorResponse=new HashMap<>();
        exception.getBindingResult().getAllErrors().forEach(error->{
                String errorMessage=error.getDefaultMessage();
                String field=((FieldError)error).getField();
                //gives field and message
                errorResponse.put(field,errorMessage);
        });
        ResponseEntity<Map<String,String>> error=new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        return error;

    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleSqlIntegrityConstraintViolationExceptions(SQLIntegrityConstraintViolationException exception){
        String messsage= exception.getMessage().contains("Duplicate entry")?"You are trying to provide the fields thats are already in database": exception.getMessage();
        ErrorResponse response=
                new ErrorResponse(messsage,"404",false);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }






}
