package com.falconworks.mcp.server.repository;

import com.falconworks.mcp.server.dto.OrderDetailsView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class OrderJdbcRepository {
    private final JdbcTemplate jdbcTemplate;
    private final Logger logger = LoggerFactory.getLogger(OrderJdbcRepository.class);
    public OrderJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<OrderDetailsView> fetchOrders() {
        String sql = """
                SELECT O.ORDERNUMBER, O.ORDERDATE, O.SHIPDATE, C.CUSTFIRSTNAME || ' ' || C.CUSTLASTNAME as CUSTOMERNAME,E.EMPFIRSTNAME || ' ' || E.EMPLASTNAME as EMPLOYEENAME
                FROM ORDERS AS O 
                JOIN CUSTOMERS AS C 
                ON O.CUSTOMERID = C.CUSTOMERID 
                JOIN EMPLOYEES AS E 
                ON O.EMPLOYEEID = E.EMPLOYEEID
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
        {
            LocalDate orderDate = rs.getDate("ORDERDATE").toLocalDate();
            LocalDate shipDate = rs.getDate("SHIPDATE").toLocalDate();
            return new OrderDetailsView(
                rs.getInt("ORDERNUMBER"),
                    orderDate,
                    shipDate,
                    rs.getString("CUSTOMERNAME"),
                    rs.getString("EMPLOYEENAME")
        );
        });
    }

    public List<OrderDetailsView> fetchOrdersByCustomerId(Integer customerId) {

        String sql = """
                SELECT O.ORDERNUMBER, O.ORDERDATE, O.SHIPDATE, C.CUSTFIRSTNAME || ' ' || C.CUSTLASTNAME as CUSTOMERNAME,E.EMPFIRSTNAME || ' ' || E.EMPLASTNAME as EMPLOYEENAME
                FROM ORDERS AS O 
                JOIN CUSTOMERS AS C 
                ON O.CUSTOMERID = C.CUSTOMERID 
                JOIN EMPLOYEES AS E 
                ON O.EMPLOYEEID = E.EMPLOYEEID
                WHERE C.CUSTOMERID = ?
                """;

        var orderList =  jdbcTemplate.query(sql, (rs, rowNum) ->
        {
            LocalDate orderDate = rs.getDate("ORDERDATE").toLocalDate();
            LocalDate shipDate = rs.getDate("SHIPDATE").toLocalDate();
            return new OrderDetailsView(
                    rs.getInt("ORDERNUMBER"),
                    orderDate,
                    shipDate,
                    rs.getString("CUSTOMERNAME"),
                    rs.getString("EMPLOYEENAME")
            );
        }, customerId);
        logger.info("Total orders : {}", orderList.size());
        return orderList;
    }
}
