package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Getter
@Setter
@Document(collection = "staff")
public class Staff {
    @Id
    private String id;

    @Field("Name")
    private String name;

    @Field("Role")
    private String role;

    @Field("Contact")
    private String contact;

    @Field("HireDate")
    private String hireDate;
}
