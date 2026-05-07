package com.nimbleways.springboilerplate.services;

import com.nimbleways.springboilerplate.entities.ProductType;
import com.nimbleways.springboilerplate.exceptions.UnsupportedProductTypeException;
import com.nimbleways.springboilerplate.services.processors.ExpirableProductProcessor;
import com.nimbleways.springboilerplate.services.processors.SeasonalProductProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductProcessorFactoryTest {

    @Mock
    private SeasonalProductProcessor seasonalProcessor;

    @Mock
    private ExpirableProductProcessor expirableProcessor;

    private ProductProcessorFactory factory;

    @BeforeEach
    void setUp() {

        when(seasonalProcessor.supportedType())
                .thenReturn(ProductType.SEASONAL);

        when(expirableProcessor.supportedType())
                .thenReturn(ProductType.EXPIRABLE);

        factory = new ProductProcessorFactory(
                List.of(seasonalProcessor, expirableProcessor)
        );
    }

    @Test
    void doit_retourner_le_processor_saisonnier() {

        ProductProcessor processor =
                factory.getProcessor(ProductType.SEASONAL);

        assertEquals(seasonalProcessor, processor);
    }

    @Test
    void doit_retourner_le_processor_expirable() {

        ProductProcessor processor =
                factory.getProcessor(ProductType.EXPIRABLE);

        assertEquals(expirableProcessor, processor);
    }

    @Test
    void doit_lever_une_exception_si_le_type_n_est_pas_supporte() {

        assertThrows(
                UnsupportedProductTypeException.class,
                () -> factory.getProcessor(ProductType.NORMAL)
        );
    }
}
