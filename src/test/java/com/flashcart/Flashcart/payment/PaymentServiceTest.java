package com.flashcart.Flashcart.payment;

import com.flashcart.Flashcart.common.domain.Money;
import com.flashcart.Flashcart.payment.application.PaymentService;
import com.flashcart.Flashcart.payment.domain.*;
import com.flashcart.Flashcart.payment.infrastructure.PaymentProcessorFactory;
import com.flashcart.Flashcart.payment.infrastructure.RazorpayProcessor;
import com.flashcart.Flashcart.payment.infrastructure.StripeProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentProcessorFactory factory;
    @Mock
    private PaymentProcessor processor;

    @InjectMocks
    private PaymentService service;
    private PaymentRequest request;

    @BeforeEach
    void setup(){
        Money price=new Money(new BigDecimal("5000"), Currency.getInstance("INR"));
        request=new PaymentRequest(UUID.randomUUID(),price,"123456");
    }
    @Test
    void checkRazorPayProcessor(){
        PaymentResult res=new PaymentResult(
                "STRIPE-DEMO-" + UUID.randomUUID(),
                PaymentProvider.RAZORPAY,
                PaymentStatus.PENDING,
                "Simulated Stripe payment initiated"
        );
        when(processor.process(request)).thenReturn(res);
        when(factory.getProcessor(PaymentProvider.RAZORPAY)).thenReturn(processor);
        PaymentResult result=service.initiatePayment(PaymentProvider.RAZORPAY,request);


        assertEquals(res.provider(),result.provider());
        verify(factory).getProcessor(PaymentProvider.RAZORPAY);
        verify(processor).process(request);
    }


}
