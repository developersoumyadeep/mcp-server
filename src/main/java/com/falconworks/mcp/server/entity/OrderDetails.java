package com.falconworks.mcp.server.entity;

import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


@Table(name = "orderdetails")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderDetails implements Serializable {
    @Id
    private Integer orderNumber;
    private Integer productNumber;
    private Double quotedPrice;
    private Integer quantityOrdered;
}