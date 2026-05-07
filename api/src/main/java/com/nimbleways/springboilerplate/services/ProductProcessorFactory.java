package com.nimbleways.springboilerplate.services;


import com.nimbleways.springboilerplate.exceptions.UnsupportedProductTypeException;
import com.nimbleways.springboilerplate.entities.ProductType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class ProductProcessorFactory {

    private final Map<ProductType, ProductProcessor> processors;

    public ProductProcessorFactory(
            List<ProductProcessor> processorList) {

        this.processors = processorList.stream()
                .collect(Collectors.toMap(
                        ProductProcessor::supportedType,
                        Function.identity()
                ));
    }

    public ProductProcessor getProcessor(ProductType type) {

        return Optional.ofNullable(processors.get(type))
                .orElseThrow(() ->
                        new UnsupportedProductTypeException(type));
    }
}
