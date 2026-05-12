package com.example.demo.repository;

import com.example.demo.entity.Medications;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicationsRepository extends MongoRepository<Medications, String> {

}