package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Getter
@Setter
@Document(collection = "medications")
public class Medications {
    @Id
    private String id;

    @Field("MedName")
    private String medName;

    @Field("Stocklevel")
    private int stockLevel;

    @Field("Manufacturer")
    private String manufacturer;

}