package com.smartagro.controller;

import com.smartagro.dto.OrderDTO;
import com.smartagro.entity.Order;
import com.smartagro.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*") // allow frontend requests
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    public ResponseEntity<Order> createOrder(@RequestBody OrderDTO orderDTO) {
        Order order = new Order();

        // Map frontend fields to entity
        order.setProduct(orderDTO.getProductName());
        order.setUnitPrice(orderDTO.getUnitPrice());
        order.setQuantity(orderDTO.getQuantity());
        order.setTotalPrice(orderDTO.getTotalPrice());
        order.setFullName(orderDTO.getFullName());
        order.setEmail(orderDTO.getEmail());
        order.setPhoneNo(orderDTO.getPhoneNumber());
        order.setAddress(orderDTO.getAddress());
        order.setCity(orderDTO.getCity());
        order.setState(orderDTO.getState());
        order.setZipcode(orderDTO.getZipCode());
        order.setPaymentMethod(orderDTO.getPaymentMethod());

        // Save order to DB
        Order savedOrder = orderService.saveOrder(order);

        return ResponseEntity.ok(savedOrder);
    }
}
