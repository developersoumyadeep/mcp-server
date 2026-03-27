package com.falconworks.mcp.server.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Table(name = "employees")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employee {


    @Id
    private Integer employeeId;


    private String firstName;


    private String lastName;


    private String streetAddress;


    private String city;


    private String state;


    private String zipCode;


    private Short areaCode;


    private String phoneNumber;


    private LocalDate birthDate;
}
