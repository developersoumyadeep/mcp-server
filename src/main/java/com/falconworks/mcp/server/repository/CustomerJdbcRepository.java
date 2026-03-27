package com.falconworks.mcp.server.repository;

import com.falconworks.mcp.server.entity.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerJdbcRepository  extends CrudRepository<Customer, Integer> {
}
