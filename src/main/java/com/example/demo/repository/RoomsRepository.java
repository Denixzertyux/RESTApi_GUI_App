package com.example.demo.repository;

import com.example.demo.entity.Rooms;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomsRepository extends MongoRepository<Rooms, String> {

}