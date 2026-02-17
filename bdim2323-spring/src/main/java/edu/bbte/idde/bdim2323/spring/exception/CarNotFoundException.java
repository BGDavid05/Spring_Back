package edu.bbte.idde.bdim2323.spring.exception;

public class CarNotFoundException extends Exception {

    public CarNotFoundException(String message) {
        super(message);
    }

    public CarNotFoundException(Long id) {
        super("Car with ID " + id + " not found!");
    }
}
