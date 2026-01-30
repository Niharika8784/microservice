package com.practice.microservices.exception;

public class ResourceNotFoundException extends RuntimeException{
    
    // extra property
    public ResourceNotFoundException(){
        super(" Resource not found on server !");
    }

    public ResourceNotFoundException(String message){
        super(message);
    }
}
