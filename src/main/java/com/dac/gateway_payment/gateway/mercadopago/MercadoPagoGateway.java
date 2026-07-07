package com.dac.gateway_payment.gateway.mercadopago;

import com.dac.gateway_payment.gateway.PaymentGateway;
import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.gateway.mercadopago.dto.MercadoPagoRequest;
import com.dac.gateway_payment.gateway.mercadopago.dto.MercadoPagoResponse;
import com.dac.gateway_payment.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class MercadoPagoGateway implements PaymentGateway {

    private final RestClient restClient;

    @Value("${mercadopago.api.token}")
    private String accessToken;

    public MercadoPagoGateway() {
        this.restClient = RestClient.builder().baseUrl("https://api.mercadopago.com/v1").build();
    }

    @Override
    public GatewayPaymentResponse createPayment(Order order) {

        MercadoPagoRequest.ItemDTO item = new MercadoPagoRequest.ItemDTO(order.getDescription(), 1, order.getAmount());

        MercadoPagoRequest mpRequest = new MercadoPagoRequest(List.of(item));

        try{
            MercadoPagoResponse mpResponse = this.restClient.post()
                    .uri("/checkout/preferences")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(mpRequest)
                    .retrieve()
                    .body(MercadoPagoResponse.class);

            if (mpResponse != null){
                return new GatewayPaymentResponse(mpResponse.getId(), mpResponse.getInitPoint(), "PENDING");
            }

            throw new RuntimeException("Resposta nula do Mercado Pago");
        } catch (Exception e) {
            throw new RuntimeException("Erro de comunicação com o Mercado Pago: " + e.getMessage(), e);
        }
    }
}
