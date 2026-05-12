package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "wards")
public class Wards {
    @Id
    private String id;

    @Field("WardType")
    private String wardType;

    @Field("Capacity")
    private int capacity;

}
