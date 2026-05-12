package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "patients")
public class Patients {
    @Id
    private String id;

    @Field("Name")
    private String name;

    @Field("DOB")
    private String dob;

    @Field("Gender")
    private String gender;

    @Field("Contact")
    private String contact;

    @Field("Address")
    private String address;
}
