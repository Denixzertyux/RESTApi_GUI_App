package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;
import java.io.Serializable;

@Data
public class MedicalRecordId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Field("RecordID")
    private String recordId;

    @Field("PatientID")
    private String patientId;

    public MedicalRecordId() {}

    public MedicalRecordId(String recordId, String patientId) {
        this.recordId = recordId;
        this.patientId = patientId;
    }
}