package com.oualid.StudentService.Exceptions;

public class ResourceNotFoundException extends  RuntimeException  {
    public ResourceNotFoundException(String message){
        super(message);
    }
}
