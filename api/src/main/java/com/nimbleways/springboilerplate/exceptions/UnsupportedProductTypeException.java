package com.nimbleways.springboilerplate.exceptions;


import com.nimbleways.springboilerplate.entities.ProductType;

public class UnsupportedProductTypeException extends RuntimeException {

    public UnsupportedProductTypeException(ProductType type) {
        super("Aucun processor existant pour ce type de produit : " + type.name());
    }
}