package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "doctors")
public class Doctors {
    @Id
    private String id;

    @Field("StaffID")
    private String staffId;

    @Field("Specialization")
    private int specialization;

    @Field("DeptID")
    private String deptId;

}
