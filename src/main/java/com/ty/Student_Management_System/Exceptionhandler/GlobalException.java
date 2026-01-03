package com.ty.Student_Management_System.Exceptionhandler;

import com.ty.Student_Management_System.Response.Responsehandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
 public class GlobalException {

    @ExceptionHandler(value = UserNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<Responsehandler> handleUserNotFound(UserNotFound e) {
         return Responsehandler.generate(null,e.getMessage(), HttpStatus.NOT_FOUND);
    }
}
