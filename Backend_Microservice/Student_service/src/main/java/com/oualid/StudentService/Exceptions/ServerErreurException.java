package com.oualid.StudentService.Exceptions;

public class ServerErreurException extends  RuntimeException{
    public ServerErreurException(String message){
        super(message);
    }
}
