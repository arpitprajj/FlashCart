package com.flashcart.Flashcart.product.application;

import com.flashcart.Flashcart.common.domain.Money;
import com.flashcart.Flashcart.product.domain.Product;
import com.flashcart.Flashcart.product.domain.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    ProductRepository repository;
    @InjectMocks
    ProductService service;
    Money price;
    Product existingProduct;
    CreateProductCommand command;
    @BeforeEach
    void setup(){
        price=new Money(new BigDecimal("4000"), Currency.getInstance("INR"));
        command = new CreateProductCommand(
                "PHONE_001",
                "Smartphone",
                "128GB smartphone",
                price
        );
        existingProduct=new Product(
                "PHONE_001",
                "Smartphone",
                "128GB smartphone",
                price
        );


    }
    @Test
    void createProduct(){
        Money price=new Money(new BigDecimal("4000"), Currency.getInstance("INR"));
        CreateProductCommand command =
                new CreateProductCommand(
                        "PHONE_001",
                        "Smartphone",
                        "128GB smartphone",
                        price
                );
        when(repository.findBySku("PHONE_001")).thenReturn(Optional.empty());
        when(repository.save(any(Product.class))).thenAnswer(invocation->invocation.getArgument(0));

        Product result=service.createProduct(command);
        assertEquals("PHONE_001",result.getSku());


    }
    @Test
    void checkDuplicateProduct(){
        when(repository.findBySku("PHONE_001")).thenReturn(Optional.of(existingProduct));
        assertThrows(Exception.class,()->service.createProduct(command));
        verify(repository).findBySku("PHONE_001");
    }



}
