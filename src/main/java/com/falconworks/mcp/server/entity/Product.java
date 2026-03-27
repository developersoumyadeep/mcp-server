package com.falconworks.mcp.server.entity;

import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {
    @Id
    private Integer productNumber;
    private String productName;
    private Double retailPrice;
    private Integer quantityOnHand;
    private Integer categoryId;
}
