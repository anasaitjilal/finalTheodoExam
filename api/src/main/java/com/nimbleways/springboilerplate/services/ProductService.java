package com.nimbleways.springboilerplate.services;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final NotificationService notificationService;


    public void notifyDelay(int leadTime, Product product) {
        product.setLeadTime(leadTime);
        save(product);
        notificationService.sendDelayNotification(leadTime, product.getName());
    }

    public void handleSeasonalProduct(Product product) {

        LocalDate today = today();

        if (isBeforeSeason(product, today)) {
            handleBeforeSeason(product);
        } else if (isAfterSeasonCapacity(product, today)) {
            handleOutOfSeason(product);
        } else {
            notifyDelay(product.getLeadTime(), product);
        }
    }

    public void handleExpiredProduct(Product product) {

        if (isValidStock(product)) {
            decreaseStock(product);
        } else {
            handleExpired(product);
        }
    }



    private boolean isValidStock(Product product) {
        return product.getAvailable() > 0
                && product.getExpiryDate().isAfter(today());
    }

    private boolean isBeforeSeason(Product product, LocalDate today) {
        return product.getSeasonStartDate().isAfter(today);
    }

    private boolean isAfterSeasonCapacity(Product product, LocalDate today) {
        return today.plusDays(product.getLeadTime())
                .isAfter(product.getSeasonEndDate());
    }


    private void handleBeforeSeason(Product product) {
        notificationService.sendOutOfStockNotification(product.getName());
        save(product);
    }

    private void handleOutOfSeason(Product product) {
        notificationService.sendOutOfStockNotification(product.getName());
        product.setAvailable(0);
        save(product);
    }

    private void handleExpired(Product product) {
        notificationService.sendExpirationNotification(
                product.getName(),
                product.getExpiryDate()
        );

        product.setAvailable(0);
        save(product);
    }

    private void decreaseStock(Product product) {
        product.setAvailable(product.getAvailable() - 1);
        save(product);
    }


    private void save(Product product) {
        productRepository.save(product);
    }

    private LocalDate today() {
        return LocalDate.now();
    }
}