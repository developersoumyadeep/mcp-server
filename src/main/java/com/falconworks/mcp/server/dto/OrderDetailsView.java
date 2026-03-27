package com.falconworks.mcp.server.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderDetailsView {
    private Integer orderNumber;
    private LocalDate orderDate;
    private LocalDate shipDate;
    private String customerName;
    private String employeeName;
}
