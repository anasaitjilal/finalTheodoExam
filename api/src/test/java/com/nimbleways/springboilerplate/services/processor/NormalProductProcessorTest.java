package com.nimbleways.springboilerplate.services.processor;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.NotificationService;
import com.nimbleways.springboilerplate.services.ProductService;
import com.nimbleways.springboilerplate.services.processors.NormalProductProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.testng.Assert.assertEquals;

@ExtendWith(MockitoExtension.class)
class NormalProductProcessorTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductService productService;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private NormalProductProcessor normalProductProcessor;

    @Test
    void should_decrease_stock_and_save_product() {


        Product product = new Product();
        product.setAvailable(10);
        product.setLeadTime(5);
        product.setName("RJ45 Cable");

        normalProductProcessor.process(product);

        assertEquals(9, product.getAvailable());

        Mockito.verify(productRepository).save(product);
        Mockito.verifyNoInteractions(notificationService);
    }


    @Test
    void should_send_delay_notification_when_no_stock() {

        Product product = new Product();
        product.setAvailable(0);
        product.setLeadTime(15);
        product.setName("RJ45 Cable");

        normalProductProcessor.process(product);

        Mockito.verify(productService)
                .notifyDelay(15, product);
    }
}