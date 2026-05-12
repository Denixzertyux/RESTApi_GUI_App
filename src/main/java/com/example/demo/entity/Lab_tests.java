package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "lab_tests")
public class Lab_tests {
    @Id
    private String id;

    @Field("TestName")
    private String testName;

    @Field("Cost")
    private int cost;

    @Field("Description")
    private String description;
}
