package com.dac.gateway_payment.gateway.mercadopago.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class MercadoPagoSearchResponse {

    private List<PaymentResult> results;

    @Data
    public static class PaymentResult {
        private Long id;
        private String status;

        @JsonProperty("external_reference")
        private String externalReference;
    }
}
