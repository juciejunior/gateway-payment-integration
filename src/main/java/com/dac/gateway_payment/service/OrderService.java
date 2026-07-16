package com.dac.gateway_payment.service;

import com.dac.gateway_payment.dto.OrderRequestDTO;
import com.dac.gateway_payment.dto.OrderResponseDTO;
import com.dac.gateway_payment.gateway.PaymentGateway;
import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.model.Order;
import com.dac.gateway_payment.model.OrderStatus;
import com.dac.gateway_payment.repository.OrderRepository;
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

    private final OrderRepository orderRepository;
    private final PaymentGateway paymentGateway;

    public OrderResponseDTO createOrder(OrderRequestDTO request){
        Order newOrder = new Order();
        newOrder.setDescription(request.getDescription());
        newOrder.setAmount(request.getAmount());
        newOrder.setOrderStatus(OrderStatus.PENDING);

        GatewayPaymentResponse gatewayResponse = paymentGateway.createPayment(newOrder);
        newOrder.setPaymentUrl(gatewayResponse.getPaymentUrl());

        Order savedOrder = orderRepository.save(newOrder);

        OrderResponseDTO response = new OrderResponseDTO();
        response.setId(savedOrder.getId().toString());
        response.setDescription(savedOrder.getDescription());
        response.setAmount(savedOrder.getAmount());
        response.setStatus(savedOrder.getOrderStatus());
        response.setPaymentUrl(savedOrder.getPaymentUrl());

        return response;
    }

    public List<OrderResponseDTO> listOrders(){

        return orderRepository.findAll().stream()
                .map(order -> {
                    OrderResponseDTO dto = new OrderResponseDTO();
                    dto.setId(order.getId().toString());
                    dto.setDescription(order.getDescription());
                    dto.setAmount(order.getAmount());
                    dto.setStatus(order.getOrderStatus());
                    dto.setPaymentUrl(order.getPaymentUrl());
                    return dto;
                })
                .toList();
    }
}
