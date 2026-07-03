package com.dac.gateway_payment.service;

import com.dac.gateway_payment.dto.OrderRequestDTO;
import com.dac.gateway_payment.dto.OrderResponseDTO;
import com.dac.gateway_payment.model.Order;
import com.dac.gateway_payment.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class OrderService {

    private final List<Order> repository = new CopyOnWriteArrayList<>();

    public OrderResponseDTO createOrder(OrderRequestDTO request){
        Order newOrder = new Order();
        newOrder.setDescription(request.getDescription());
        newOrder.setAmount(request.getAmount());
        newOrder.setOrderStatus(OrderStatus.PENDING);

        repository.add(newOrder);

        OrderResponseDTO response = new OrderResponseDTO();
        response.setId(newOrder.getId());
        response.setDescription(newOrder.getDescription());
        response.setAmount(newOrder.getAmount());
        response.setStatus(newOrder.getOrderStatus());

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
                    return dto;
                })
                .toList();
    }
}
