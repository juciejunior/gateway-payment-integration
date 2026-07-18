package com.dac.gateway_payment.gateway;

import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.model.Order;
import com.dac.gateway_payment.model.OrderStatus;

public interface PaymentGateway {

    GatewayPaymentResponse createPayment(Order order);

    OrderStatus getPaymentStatus(String externalReference);
}
