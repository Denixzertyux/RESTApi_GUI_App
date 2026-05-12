package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "staff_payroll")
public class Staff_payroll {
    @Id
    private String id;

    @Field("EmployeeID")
    private String employeeId;

    @Field("Salary")
    private int salary;

    @Field("PayDate")
    private String payDate;

}