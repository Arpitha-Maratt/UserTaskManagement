package com.arpitha.UserTaskManagement.exception;

public class ResourceNotFoundException
        extends RuntimeException {

    public ResourceNotFoundException(
            String message){

        super(message);
    }
}
