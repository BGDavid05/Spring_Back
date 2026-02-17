package edu.bbte.idde.springboot.exception;

//  Custom exception for user not found 
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }

    public UserNotFoundException(Long id) {
        super("User not found with ID: " + id);
    }
}
