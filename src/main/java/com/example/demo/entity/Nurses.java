package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "nurses")
public class Nurses {
    @Id
    private String id;

    @Field("StaffID")
    private String staffId;

    @Field("SkillType")
    private int skillType;
}
