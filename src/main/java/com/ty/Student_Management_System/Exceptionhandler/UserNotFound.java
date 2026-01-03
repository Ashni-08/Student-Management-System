package com.ty.Student_Management_System.Exceptionhandler;

public class UserNotFound extends RuntimeException {
    public UserNotFound( String message) {
        super(message);
    }


}
