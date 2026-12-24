package com.flashcart.Flashcart.product.domain;



import com.flashcart.Flashcart.common.domain.Money;
import com.flashcart.Flashcart.product.application.CreateProductCommand;
import com.flashcart.Flashcart.product.application.ProductService;
import com.flashcart.Flashcart.product.domain.Product;
import com.flashcart.Flashcart.product.domain.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProductSuccessfully() {

        Money price = new Money(
                new BigDecimal("50000"),
                Currency.getInstance("INR")
        );

        CreateProductCommand command =
                new CreateProductCommand(
                        "PHONE-001",
                        "Smartphone",
                        "128GB smartphone",
                        price
                );

        when(repository.findBySku("PHONE-001"))
                .thenReturn(Optional.empty());

        when(repository.save(any(Product.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        Product result =
                productService.createProduct(command);

        assertNotNull(result.getId());
        assertEquals("PHONE-001", result.getSku());
        assertEquals(price, result.getPrice());

        verify(repository).findBySku("PHONE-001");

        verify(repository, times(1))
                .save(any(Product.class));
    }
}