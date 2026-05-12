package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Getter
@Setter
@Document(collection = "appointments")
public class Appointments {
    @Id
    private String id;

    @Field("PatientID")
    private String patientId;

    @Field("DoctorID")
    private String doctorId;

    @Field("Date")
    private String date;

    @Field("Status")
    private String status;
}
