package com.dac.gateway_payment.dto;

import com.dac.gateway_payment.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderResponseDTO {
    private String id;
    private String description;
    private OrderStatus status;
    private BigDecimal amount;
    private String paymentUrl;
}
