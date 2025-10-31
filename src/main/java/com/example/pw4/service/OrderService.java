package com.example.pw4.service;

import com.example.pw4.dto.OrderDto;
import com.example.pw4.model.OrderStatus;
import java.util.List;

public interface OrderService {
    List<OrderDto> getAllOrders();
    OrderDto getOrderById(Long id);
    OrderDto createOrder(OrderDto orderDto);
    OrderDto updateOrder(Long id, OrderDto orderDto);
    void deleteOrder(Long id);
    List<OrderDto> getDeletedOrders();
    void restoreOrder(Long id);
    void updateOrderStatus(Long id, OrderStatus orderStatus);
    List<OrderDto> getOrdersByUser(Long userId);
    List<OrderDto> getOrdersByUsername(String username);
    OrderDto createOrderFromCart(String username, OrderDto orderDto);
}
