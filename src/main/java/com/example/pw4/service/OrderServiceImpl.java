package com.example.pw4.service;

import com.example.pw4.dto.OrderDto;
import com.example.pw4.dto.OrderItemDto;
import com.example.pw4.model.Order;
import com.example.pw4.model.OrderItem;
import com.example.pw4.model.OrderStatus;
import com.example.pw4.model.User;
import com.example.pw4.repository.OrderRepository;
import com.example.pw4.repository.UserRepository;
import com.example.pw4.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getAllOrders() {
        return orderRepository.findByDeletedFalse().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDto getOrderById(Long id) {
        Order order = orderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден с id: " + id));
        return convertToDto(order);
    }

    @Override
    public OrderDto createOrder(OrderDto orderDto) {
        Order order = convertToEntity(orderDto);
        order.setOrderNumber(generateOrderNumber());
        order = orderRepository.save(order);
        return convertToDto(order);
    }

    @Override
    public OrderDto updateOrder(Long id, OrderDto orderDto) {
        Order existingOrder = orderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден с id: " + id));
        
        existingOrder.setTotalAmount(orderDto.getTotalAmount());
        existingOrder.setOrderStatus(orderDto.getOrderStatus());
        existingOrder.setShippingAddress(orderDto.getShippingAddress());
        existingOrder.setCustomerName(orderDto.getCustomerName());
        existingOrder.setCustomerPhone(orderDto.getCustomerPhone());
        existingOrder.setCustomerEmail(orderDto.getCustomerEmail());
        existingOrder.setNotes(orderDto.getNotes());
        existingOrder.setUpdatedAt(LocalDateTime.now());
        
        Order updatedOrder = orderRepository.save(existingOrder);
        return convertToDto(updatedOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        Order order = orderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден с id: " + id));
        order.setDeleted(true);
        orderRepository.save(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getDeletedOrders() {
        return orderRepository.findAll().stream()
                .filter(order -> order.getDeleted())
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void restoreOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден с id: " + id));
        order.setDeleted(false);
        orderRepository.save(order);
    }

    @Override
    public void updateOrderStatus(Long id, OrderStatus orderStatus) {
        Order order = orderRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден с id: " + id));
        order.setOrderStatus(orderStatus);
        order.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getOrdersByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден с id: " + userId));
        return orderRepository.findByUserAndDeletedFalse(user).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private String generateOrderNumber() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private OrderDto convertToDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setShippingAddress(order.getShippingAddress());
        dto.setCustomerName(order.getCustomerName());
        dto.setCustomerPhone(order.getCustomerPhone());
        dto.setCustomerEmail(order.getCustomerEmail());
        dto.setNotes(order.getNotes());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());
        
        if (order.getUser() != null) {
            dto.setUserId(order.getUser().getId());
            dto.setUsername(order.getUser().getUsername());
        }
        
        // Конвертируем позиции заказа
        if (order.getOrderItems() != null) {
            List<OrderItemDto> orderItemDtos = order.getOrderItems().stream()
                    .map(this::convertOrderItemToDto)
                    .collect(Collectors.toList());
            dto.setOrderItems(orderItemDtos);
        }
        
        return dto;
    }

    private OrderItemDto convertOrderItemToDto(OrderItem orderItem) {
        OrderItemDto dto = new OrderItemDto();
        dto.setId(orderItem.getId());
        dto.setQuantity(orderItem.getQuantity());
        dto.setUnitPrice(orderItem.getUnitPrice());
        dto.setTotalPrice(orderItem.getTotalPrice());
        
        if (orderItem.getOrder() != null) {
            dto.setOrderId(orderItem.getOrder().getId());
        }
        
        if (orderItem.getProduct() != null) {
            dto.setProductId(orderItem.getProduct().getId());
            dto.setProductName(orderItem.getProduct().getProductName());
            dto.setProductImageURL(orderItem.getProduct().getProductImageURL());
        }
        
        return dto;
    }

    private Order convertToEntity(OrderDto orderDto) {
        Order order = new Order();
        order.setTotalAmount(orderDto.getTotalAmount());
        order.setOrderStatus(orderDto.getOrderStatus() != null ? orderDto.getOrderStatus() : OrderStatus.PENDING);
        order.setShippingAddress(orderDto.getShippingAddress());
        order.setCustomerName(orderDto.getCustomerName());
        order.setCustomerPhone(orderDto.getCustomerPhone());
        order.setCustomerEmail(orderDto.getCustomerEmail());
        order.setNotes(orderDto.getNotes());
        
        if (orderDto.getUserId() != null) {
            User user = userRepository.findById(orderDto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден с id: " + orderDto.getUserId()));
            order.setUser(user);
        }
        
        return order;
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getOrdersByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        return orderRepository.findByUserAndDeletedFalse(user).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto createOrderFromCart(String username, OrderDto orderDto) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: " + username));
        
        // Создаем заказ
        Order order = new Order();
        order.setOrderNumber(generateOrderNumber());
        order.setTotalAmount(orderDto.getTotalAmount());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setShippingAddress(orderDto.getShippingAddress());
        order.setCustomerName(orderDto.getCustomerName());
        order.setCustomerPhone(orderDto.getCustomerPhone());
        order.setCustomerEmail(orderDto.getCustomerEmail());
        order.setNotes(orderDto.getNotes());
        order.setUser(user);
        
        order = orderRepository.save(order);
        return convertToDto(order);
    }
}
