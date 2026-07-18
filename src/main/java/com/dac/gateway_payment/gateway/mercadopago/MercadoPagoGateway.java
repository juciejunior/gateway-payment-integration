package com.dac.gateway_payment.gateway.mercadopago;

import com.dac.gateway_payment.exception.PaymentGatewayException;
import com.dac.gateway_payment.gateway.PaymentGateway;
import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.gateway.mercadopago.dto.MercadoPagoRequest;
import com.dac.gateway_payment.gateway.mercadopago.dto.MercadoPagoResponse;
import com.dac.gateway_payment.gateway.mercadopago.dto.MercadoPagoSearchResponse;
import com.dac.gateway_payment.model.Order;
import com.dac.gateway_payment.model.OrderStatus;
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
        this.restClient = RestClient.builder().baseUrl("https://api.mercadopago.com").build();
    }

    @Override
    public GatewayPaymentResponse createPayment(Order order) {

        MercadoPagoRequest.ItemDTO item = new MercadoPagoRequest.ItemDTO(order.getDescription(), 1, order.getAmount());

        MercadoPagoRequest mpRequest = new MercadoPagoRequest(List.of(item), order.getId().toString());

        try {
            MercadoPagoResponse mpResponse = this.restClient.post()
                    .uri("/checkout/preferences")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(mpRequest)
                    .retrieve()
                    .body(MercadoPagoResponse.class);

            if (mpResponse != null) {
                return new GatewayPaymentResponse(mpResponse.getId(), mpResponse.getInitPoint(), "PENDING");
            }

            throw new PaymentGatewayException("Resposta nula do Mercado Pago");
        } catch (PaymentGatewayException e) {
            throw e;
        } catch (Exception e) {
            throw new PaymentGatewayException("Erro de comunicação com o Mercado Pago: " + e.getMessage(), e);
        }
    }

    @Override
    public OrderStatus getPaymentStatus(String externalReference) {
        try {
            MercadoPagoSearchResponse response = this.restClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/v1/payments/search")
                            .queryParam("external_reference", externalReference)
                            .build())
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                    .retrieve()
                    .body(MercadoPagoSearchResponse.class);

            if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
                return OrderStatus.PENDING;
            }

            String mpStatus = response.getResults().get(0).getStatus();
            return mapStatus(mpStatus);
        } catch (Exception e) {
            throw new PaymentGatewayException("Erro ao consultar status no Mercado Pago: " + e.getMessage(), e);
        }
    }

    private OrderStatus mapStatus(String mpStatus) {
        if (mpStatus == null) {
            return OrderStatus.PENDING;
        }
        return switch (mpStatus) {
            case "approved" -> OrderStatus.APPROVED;
            case "rejected" -> OrderStatus.REJECTED;
            case "cancelled", "refunded", "charged_back" -> OrderStatus.CANCELED;
            default -> OrderStatus.PENDING; // pending, in_process, authorized, in_mediation
        };
    }
}
