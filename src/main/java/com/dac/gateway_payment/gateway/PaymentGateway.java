package com.dac.gateway_payment.gateway;

import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.model.Order;

public interface PaymentGateway {

    GatewayPaymentResponse createPayment(Order order);
}
