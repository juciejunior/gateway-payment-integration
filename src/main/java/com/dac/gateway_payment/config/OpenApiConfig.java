package com.dac.gateway_payment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gatewayPaymentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Gateway Payment API")
                        .description("API de integração com gateway de pagamento (Mercado Pago) para cadastro de pedidos, geração e consulta de pagamentos.")
                        .version("v1.0"));
    }
}
