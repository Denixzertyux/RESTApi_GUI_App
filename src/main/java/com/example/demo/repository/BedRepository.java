package com.example.demo.repository;

import com.example.demo.entity.Beds;
import com.example.demo.entity.BedId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BedRepository extends MongoRepository<Beds, BedId> {

    List<Beds> findByOccupiedFalse();

    List<Beds> findByIdRoomId(String roomId);
}