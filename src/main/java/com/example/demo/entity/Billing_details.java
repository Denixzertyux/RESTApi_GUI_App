package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "billing_details")
public class Billing_details {
    @Id
    private String id;

    @Field("InvoiceID")
    private String invoiceId;

    @Field("ServiceDescription")
    private String serviceDescription;

    @Field("Amount")
    private int amount;

}