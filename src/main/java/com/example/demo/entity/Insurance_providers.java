package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "insurance_providers")
public class Insurance_providers {
    @Id
    private String id;

    @Field("CompanyName")
    private String companyName;

    @Field("Contact")
    private String contact;

    @Field("Address")
    private String address;
}
