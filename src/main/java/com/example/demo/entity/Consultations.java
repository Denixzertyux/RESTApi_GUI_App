package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "consultations")
public class Consultations {
    @Id
    private String id;

    @Field("RecordID")
    private String recordId;

    @Field("DoctorID")
    private String doctorId;

    @Field("ConsultationDate")
    private String consultationDate;

    @Field("Notes")
    private String notes;
}