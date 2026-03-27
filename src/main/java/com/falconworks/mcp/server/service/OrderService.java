package com.falconworks.mcp.server.service;

import com.falconworks.mcp.server.dto.OrderDetailsView;
import com.falconworks.mcp.server.entity.Order;
import com.falconworks.mcp.server.repository.OrderJdbcRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderJdbcRepository orderJdbcRepository;
    private final Logger logger = LoggerFactory.getLogger(OrderService.class);

    public OrderService(OrderJdbcRepository orderJdbcRepository) {
        this.orderJdbcRepository = orderJdbcRepository;
    }

    public List<OrderDetailsView> findAll() {
        logger.info("Fetching all orders");
       return  orderJdbcRepository.fetchOrders();
    }

    public List<OrderDetailsView> findByCustomerId(Integer customerId) {
        logger.info("Fetching orders by customer id {}", customerId);
        return orderJdbcRepository.fetchOrdersByCustomerId(customerId);
    }
}
