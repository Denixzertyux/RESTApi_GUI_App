package com.example.demo.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;
import java.io.Serializable;

@Data
public class BedId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Field("RoomID")
    private String roomId;

    @Field("BedNumber")
    private int bedNumber;

    // Default constructor is required for Spring Data
    public BedId() {}

    public BedId(String roomId, int bedNumber) {
        this.roomId = roomId;
        this.bedNumber = bedNumber;
    }
}