package edu.bbte.idde.springboot.exception;

// Custom exception for invalid orders 
public class InvalidOrderException extends RuntimeException {

    public InvalidOrderException(String message) {
        super(message);
    }
}
