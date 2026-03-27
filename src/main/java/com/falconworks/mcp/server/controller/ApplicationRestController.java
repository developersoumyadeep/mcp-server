package com.falconworks.mcp.server.controller;

import com.falconworks.mcp.server.dto.OrderDetailsView;
import com.falconworks.mcp.server.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApplicationRestController {

    private final OrderService orderService;

    public ApplicationRestController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public List<OrderDetailsView> fetchOrders() {
        return  orderService.findAll();

    }

}
