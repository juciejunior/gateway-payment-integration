package com.dac.gateway_payment.gateway.mercadopago.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MercadoPagoRequest {

    private List<ItemDTO> items;

    @JsonProperty("external_reference")
    private String externalReference;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemDTO {
        private String title;
        private Integer quantity;

        @JsonProperty("unit_price")
        private BigDecimal unitPrice;
    }
}
