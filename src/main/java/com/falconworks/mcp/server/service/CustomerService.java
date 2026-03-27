package com.falconworks.mcp.server.service;

import com.falconworks.mcp.server.entity.Customer;
import com.falconworks.mcp.server.repository.CustomerJdbcRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerService {

    private CustomerJdbcRepository customerJdbcRepository;

    public Customer findCustomerById(Integer customerId) {
        return customerJdbcRepository.findById(customerId).orElse(null);
    }
}
