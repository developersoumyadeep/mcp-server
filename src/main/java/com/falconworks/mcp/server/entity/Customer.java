package com.falconworks.mcp.server.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "customers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer {

    @Id
    @Column("customerid")
    private Integer customerId;


    @Column("custfirstname")
    private String firstName;

    @Column("custlastname")
    private String lastName;

    @Column("custstreetaddress")
    private String streetAddress;

    @Column("custcity")
    private String city;

    @Column("custstate")
    private String state;

    @Column("custzipcode")
    private String zipCode;

    @Column("custareacode")
    private Short areaCode;

    @Column("custphonenumber")
    private String phoneNumber;
}
