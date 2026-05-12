package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "invoices")
public class Invoices {
    @Id
    private String id;

    @Field("PatientID")
    private String patientId;

    @Field("TotalAmount")
    private int totalAmount;

    @Field("Status")
    private String status;

    @Field("IssueDate")
    private String issueDate;
}