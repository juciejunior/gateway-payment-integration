package com.dac.gateway_payment.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class Order {

    private String id = UUID.randomUUID().toString();
    private String description;
    private BigDecimal amount;
    private OrderStatus orderStatus;
    private String paymentUrl;

}
