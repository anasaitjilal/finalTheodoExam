package com.nimbleways.springboilerplate.exceptions;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(Long id) {
        super("Order non trouvé : " + id);
    }
}