package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "departments")
public class Departments {
    @Id
    private String id;

    @Field("DeptName")
    private String deptName;

    @Field("Floor")
    private String floor;

}
