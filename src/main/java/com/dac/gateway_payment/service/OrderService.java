package com.dac.gateway_payment.service;

import com.dac.gateway_payment.dto.OrderRequestDTO;
import com.dac.gateway_payment.dto.OrderResponseDTO;
import com.dac.gateway_payment.gateway.PaymentGateway;
import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.model.Order;
import com.dac.gateway_payment.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final List<Order> repository = new CopyOnWriteArrayList<>();

    private final PaymentGateway paymentGateway;

    public OrderResponseDTO createOrder(OrderRequestDTO request){
        Order newOrder = new Order();
        newOrder.setDescription(request.getDescription());
        newOrder.setAmount(request.getAmount());
        newOrder.setOrderStatus(OrderStatus.PENDING);

        GatewayPaymentResponse gatewayResponse = paymentGateway.createPayment(newOrder);

        newOrder.setPaymentUrl(gatewayResponse.getPaymentUrl());

        repository.add(newOrder);

        OrderResponseDTO response = new OrderResponseDTO();
        response.setId(newOrder.getId());
        response.setDescription(newOrder.getDescription());
        response.setAmount(newOrder.getAmount());
        response.setStatus(newOrder.getOrderStatus());
        response.setPaymentUrl(newOrder.getPaymentUrl());

        return response;
    }

    public List<OrderResponseDTO> listOrders(){

        return repository.stream()
                .map(order -> {
                    OrderResponseDTO dto = new OrderResponseDTO();
                    dto.setId(order.getId());
                    dto.setDescription(order.getDescription());
                    dto.setAmount(order.getAmount());
                    dto.setStatus(order.getOrderStatus());
                    dto.setPaymentUrl(order.getPaymentUrl());
                    return dto;
                })
                .toList();
    }
}
