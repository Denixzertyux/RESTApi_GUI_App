package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "prescriptions")
public class Prescriptions {
    @Id
    private String id;

    @Field("RecordID")
    private String recordId;

    @Field("MedicationID")
    private String medicationId;

    @Field("Dosage")
    private String dosage;

    @Field("Frequency")
    private String frequency;

}