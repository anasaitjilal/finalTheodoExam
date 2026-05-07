package com.nimbleways.springboilerplate.services;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private ProductService productService;

    @Test
    void doit_envoyer_une_notification_de_delai() {

        Product product = new Product();

        product.setName("Cable");
        product.setLeadTime(10);

        productService.notifyDelay(10, product);

        verify(productRepository).save(product);

        verify(notificationService)
                .sendDelayNotification(10, "Cable");
    }

    @Test
    void doit_diminuer_le_stock_si_le_produit_est_valide() {

        Product product = new Product();

        product.setAvailable(5);

        product.setExpiryDate(LocalDate.now().plusDays(5));

        productService.handleExpiredProduct(product);

        assertEquals(4, product.getAvailable());

        verify(productRepository).save(product);
    }

    @Test
    void doit_gerer_un_produit_expire() {

        Product product = new Product();

        product.setName("Milk");

        product.setAvailable(5);

        product.setExpiryDate(LocalDate.now().minusDays(1));

        productService.handleExpiredProduct(product);

        assertEquals(0, product.getAvailable());

        verify(notificationService)
                .sendExpirationNotification(
                        eq("Milk"),
                        any(LocalDate.class)
                );

        verify(productRepository).save(product);
    }

    @Test
    void doit_envoyer_une_notification_avant_la_saison() {

        Product product = new Product();

        product.setName("Ice Cream");

        product.setSeasonStartDate(LocalDate.now().plusDays(10));

        product.setSeasonEndDate(LocalDate.now().plusDays(20));

        product.setLeadTime(5);

        productService.handleSeasonalProduct(product);

        verify(notificationService)
                .sendOutOfStockNotification("Ice Cream");

        verify(productRepository).save(product);
    }

    @Test
    void doit_gerer_un_produit_hors_saison() {

        Product product = new Product();

        product.setName("Ice Cream");

        product.setAvailable(10);

        product.setSeasonStartDate(LocalDate.now().minusDays(10));

        product.setSeasonEndDate(LocalDate.now().plusDays(1));

        product.setLeadTime(10);

        productService.handleSeasonalProduct(product);

        assertEquals(0, product.getAvailable());

        verify(notificationService)
                .sendOutOfStockNotification("Ice Cream");

        verify(productRepository).save(product);
    }

    @Test
    void doit_notifier_un_delai_pendant_la_saison() {

        Product product = new Product();

        product.setName("Ice Cream");

        product.setLeadTime(5);

        product.setSeasonStartDate(LocalDate.now().minusDays(5));

        product.setSeasonEndDate(LocalDate.now().plusDays(20));

        productService.handleSeasonalProduct(product);

        verify(notificationService)
                .sendDelayNotification(5, "Ice Cream");

        verify(productRepository).save(product);
    }

}