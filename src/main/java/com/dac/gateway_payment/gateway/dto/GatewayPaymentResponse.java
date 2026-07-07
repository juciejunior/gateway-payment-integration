package com.dac.gateway_payment.gateway.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GatewayPaymentResponse {

    private String gatewayTransactionId;
    private String paymentUrl;
    private String status;
}
