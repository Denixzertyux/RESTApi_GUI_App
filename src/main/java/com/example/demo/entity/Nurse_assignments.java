package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "nurse_assignments")
public class Nurse_assignments {
    @Id
    private String id;

    @Field("NurseID")
    private String nurseId;

    @Field("WardID")
    private String wardId;

    @Field("StartDate")
    private String startDate;

    @Field("EndDate")
    private String endDate;
}