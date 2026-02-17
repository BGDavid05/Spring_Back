package edu.bbte.idde.springboot.exception;

//  Custom exception for product not found 
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with ID: " + id);
    }
}
