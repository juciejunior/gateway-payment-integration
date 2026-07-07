package com.dac.gateway_payment.gateway.mercadopago.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MercadoPagoResponse {

    private String id;

    @JsonProperty("init_point")
    private String initPoint;

}
