package com.qz.notificationsystem.controllers;

import com.qz.notificationsystem.services.OrderService;
import org.springframework.web.bind.annotation.*;

/**
 * @author Harsh
 * @created 06/02/2026 - 3:44 PM
 */
@RestController
@RequestMapping("api/v1/orders")
public class OrderController {

    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{orderId}")
    public String createOrder(@PathVariable String orderId) {
        orderService.createOrder(orderId);
        return "Order placed Successfully";
    }
}
