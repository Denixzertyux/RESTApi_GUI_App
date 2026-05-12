package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "medical_records")
public class Medical_records {

    @Id
    private MedicalRecordId id; // Maps to the complex _id object in Atlas

    @Field("Diagnosis")
    private String diagnosis;

    @Field("DoctorID")
    private String doctorId; // Relational link to the Doctors collection

    @Field("CreatedAt")
    private String createdAt;
}