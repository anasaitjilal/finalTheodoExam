package com.nimbleways.springboilerplate.contollers;

import com.nimbleways.springboilerplate.dto.ProcessOrderResponse;
import com.nimbleways.springboilerplate.services.OrderService;
import com.nimbleways.springboilerplate.services.ProductProcessorFactory;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ProductProcessorFactory processorFactory;

    @PostMapping("/{orderId}/process")
    @ResponseStatus(HttpStatus.OK)
    public ProcessOrderResponse processOrder(@PathVariable Long orderId) {

        var order = orderService.getOrder(orderId);
        order.getItems()
                .forEach(product ->
                        processorFactory.getProcessor(product.getType())
                                .process(product));

        return new ProcessOrderResponse(order.getId());
    }
}
