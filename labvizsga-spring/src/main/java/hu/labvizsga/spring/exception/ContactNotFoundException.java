package hu.labvizsga.spring.exception;

public class ContactNotFoundException extends Exception{

    public ContactNotFoundException(String message) {
        super(message);
    }

    public ContactNotFoundException(Long id) {
        super("Contact with ID " + id + " not found!");
    }

}
