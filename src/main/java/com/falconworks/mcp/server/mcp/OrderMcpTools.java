package com.falconworks.mcp.server.mcp;

import com.falconworks.mcp.server.dto.OrderDetailsView;
import com.falconworks.mcp.server.entity.Customer;
import com.falconworks.mcp.server.service.CustomerService;
import com.falconworks.mcp.server.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMcpTools {

    private final OrderService orderService;
    private final CustomerService customerService;
    private final Logger logger = LoggerFactory.getLogger(OrderMcpTools.class);

    public OrderMcpTools(OrderService orderService, CustomerService customerService) {
        this.orderService = orderService;
        this.customerService = customerService;
    }

    @McpTool(name = "get_orders", description = "Fetch all orders")
    public List<OrderDetailsView> getOrders() {
        return orderService.findAll();
    }

    @McpTool(name = "get_orders_by_customer_id", description = "Fetch all orders by a customer")
    public List<OrderDetailsView> getOrdersByCustomerId(Integer customerId) {
        logger.info("Fetching orders by customer {}", customerId);
        return orderService.findByCustomerId(customerId);
    }

    @McpTool(name = "get_orders_count_by_customer_id", description = "Get number of orders by a customer")
    public Integer getOrdersCountByCustomerId(Integer customerId) {
        logger.info("Fetching number of orders by customer {}", customerId);
        return orderService.findByCustomerId(customerId).size();
    }

    @McpTool(name = "get_customer_details_by_id", description = "Get details of customer by customer id")
    public Customer getCustomerDetails(Integer customerId) {
        logger.info("Fetching details of customer by customer id {}", customerId);
        return customerService.findCustomerById(customerId);
    }
}

