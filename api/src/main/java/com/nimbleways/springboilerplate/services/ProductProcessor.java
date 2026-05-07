package com.nimbleways.springboilerplate.services;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.entities.ProductType;


public interface ProductProcessor {

    ProductType supportedType();

    void process(Product product);
}
