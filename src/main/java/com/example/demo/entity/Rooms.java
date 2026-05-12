package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "rooms")
public class Rooms {
    @Id
    private String id;

    @Field("WardID")
    private String wardId;

    @Field("RoomType")
    private String roomType;
}