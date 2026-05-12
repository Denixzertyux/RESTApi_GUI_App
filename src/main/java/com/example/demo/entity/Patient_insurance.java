package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "patient_insurance")
public class Patient_insurance {
    @Id
    private String id;

    @Field("PatientID")
    private String patientId;

    @Field("ProviderID")
    private String providerId;

    @Field("PolicyNumber")
    private String policyNumber;

    @Field("ValidTo")
    private String validTo;
}