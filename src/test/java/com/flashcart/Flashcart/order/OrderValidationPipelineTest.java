package com.flashcart.Flashcart.order;

import com.flashcart.Flashcart.order.application.validation.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;



import com.flashcart.Flashcart.common.domain.Money;
import com.flashcart.Flashcart.product.domain.Product;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderValidationPipelineTest {

    @Mock
    private OrderValidator firstValidator;

    @Mock
    private OrderValidator secondValidator;

    @Mock
    private OrderValidator thirdValidator;

    private OrderValidationPipeline pipeline;

    private OrderValidationContext context;

    @BeforeEach
    void setUp() {

        pipeline = new OrderValidationPipeline(
                List.of(
                        firstValidator,
                        secondValidator,
                        thirdValidator
                )
        );

        Money price = new Money(
                new BigDecimal("1000"),
                Currency.getInstance("INR")
        );

        Product product = new Product(
                "PHONE-001",
                "Smartphone",
                "128GB smartphone",
                price
        );

        context = new OrderValidationContext(
                UUID.randomUUID(),
                product,
                2
        );
    }

    @Test
    void shouldExecuteAllValidators() {

        pipeline.validate(context);

        verify(firstValidator).validate(context);
        verify(secondValidator).validate(context);
        verify(thirdValidator).validate(context);
    }

    @Test
    void shouldStopWhenFirstValidatorFails() {

        doThrow(new IllegalStateException(
                "Product is inactive"
        ))
                .when(firstValidator)
                .validate(context);

        IllegalStateException exception =
                assertThrows(
                        IllegalStateException.class,
                        () -> pipeline.validate(context)
                );

        assertEquals(
                "Product is inactive",
                exception.getMessage()
        );

        verify(firstValidator).validate(context);

        verifyNoInteractions(
                secondValidator,
                thirdValidator
        );
    }

    @Test
    void shouldStopWhenSecondValidatorFails() {

        doThrow(new IllegalArgumentException(
                "Purchase limit exceeded"
        ))
                .when(secondValidator)
                .validate(context);

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> pipeline.validate(context)
                );

        assertEquals(
                "Purchase limit exceeded",
                exception.getMessage()
        );

        verify(firstValidator).validate(context);
        verify(secondValidator).validate(context);

        verifyNoInteractions(thirdValidator);
    }

    @Test
    void shouldExecuteValidatorsInCorrectOrder() {

        pipeline.validate(context);

        InOrder inOrder = inOrder(
                firstValidator,
                secondValidator,
                thirdValidator
        );

        inOrder.verify(firstValidator)
                .validate(context);

        inOrder.verify(secondValidator)
                .validate(context);

        inOrder.verify(thirdValidator)
                .validate(context);

        inOrder.verifyNoMoreInteractions();

        verifyNoMoreInteractions(
                firstValidator,
                secondValidator,
                thirdValidator
        );
    }
}
