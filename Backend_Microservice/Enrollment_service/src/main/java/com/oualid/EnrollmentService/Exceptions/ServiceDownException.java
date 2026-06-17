package com.oualid.EnrollmentService.Exceptions;

public class ServiceDownException extends RuntimeException{
    public  ServiceDownException(String message){
        super(message);
    }
}
