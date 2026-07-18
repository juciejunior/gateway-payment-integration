package com.dac.gateway_payment.service;

import com.dac.gateway_payment.dto.OrderRequestDTO;
import com.dac.gateway_payment.dto.OrderResponseDTO;
import com.dac.gateway_payment.exception.OrderNotFoundException;
import com.dac.gateway_payment.gateway.PaymentGateway;
import com.dac.gateway_payment.gateway.dto.GatewayPaymentResponse;
import com.dac.gateway_payment.model.Order;
import com.dac.gateway_payment.model.OrderStatus;
import com.dac.gateway_payment.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentGateway paymentGateway;

    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        Order newOrder = new Order();
        newOrder.setDescription(request.getDescription());
        newOrder.setAmount(request.getAmount());
        newOrder.setOrderStatus(OrderStatus.PENDING);

        // salva primeiro para garantir um ID, usado como external_reference no gateway
        Order savedOrder = orderRepository.save(newOrder);

        GatewayPaymentResponse gatewayResponse = paymentGateway.createPayment(savedOrder);
        savedOrder.setPaymentUrl(gatewayResponse.getPaymentUrl());
        savedOrder.setGatewayTransactionId(gatewayResponse.getGatewayTransactionId());

        Order updatedOrder = orderRepository.save(savedOrder);

        return toResponseDTO(updatedOrder);
    }

    public List<OrderResponseDTO> listOrders() {
        return orderRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public OrderResponseDTO getOrderStatus(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Pedido não encontrado: " + id));

        OrderStatus currentStatus = paymentGateway.getPaymentStatus(order.getId().toString());
        if (currentStatus != order.getOrderStatus()) {
            order.setOrderStatus(currentStatus);
            order = orderRepository.save(order);
        }

        return toResponseDTO(order);
    }

    private OrderResponseDTO toResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId().toString());
        dto.setDescription(order.getDescription());
        dto.setAmount(order.getAmount());
        dto.setStatus(order.getOrderStatus());
        dto.setPaymentUrl(order.getPaymentUrl());
        return dto;
    }
}
