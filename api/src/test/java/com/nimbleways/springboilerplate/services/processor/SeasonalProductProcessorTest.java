package com.nimbleways.springboilerplate.services.processor;


import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.entities.ProductType;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.NotificationService;
import com.nimbleways.springboilerplate.services.ProductService;
import com.nimbleways.springboilerplate.services.processors.SeasonalProductProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SeasonalProductProcessorTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private ProductService productService;

    @InjectMocks
    private SeasonalProductProcessor seasonalProductProcessor;

    @Test
    void doit_traiter_un_produit_saisonnier() {

        Product product = new Product();

        product.setSeasonStartDate(LocalDate.now().plusDays(1));
        product.setSeasonEndDate(LocalDate.now().plusDays(10));
        product.setAvailable(10);

        seasonalProductProcessor.process(product);

        verify(productService).handleSeasonalProduct(product);
    }

    @Test
    void doit_traiter_un_produit_saisonnier_stock_vide() {

        Product product = new Product();

        product.setSeasonStartDate(LocalDate.now().minusDays(1));
        product.setSeasonEndDate(LocalDate.now().plusDays(1));
        product.setAvailable(0);

        seasonalProductProcessor.process(product);

        verify(productService).handleSeasonalProduct(product);
    }
}