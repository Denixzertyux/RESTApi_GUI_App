package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "admissions")
public class Admissions {
    @Id
    private String id;

    @Field("PatientID")
    private String patientId;

    @Field("RoomID")
    private int cost;

    @Field("AdmissionDate")
    private String date;

    @Field("DischargeDate")
    private String dischargeDate;
}
