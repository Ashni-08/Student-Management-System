package com.ty.Student_Management_System.Response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class Responsehandler {
    public static <T> ResponseEntity<Responsehandler> generate(T data, String message, HttpStatus status){
        Map<String,Object>response = new HashMap<>();
        response.put("data",data);
        response.put("message",message);
        response.put("status",status.value());
        return new ResponseEntity(response,status);

    }
}
