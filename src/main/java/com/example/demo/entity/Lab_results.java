package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "lab_results")
public class Lab_results {
    @Id
    private String id;

    @Field("RecordID")
    private String recordId;

    @Field("PatientID")
    private String patientId;

    @Field("TestID")
    private String testId;

    @Field("Findings")
    private String findings;

    @Field("Date")
    private String date;

}