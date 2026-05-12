package com.example.demo.repository;

import com.example.demo.entity.Lab_results;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LabResultsRepository extends MongoRepository<Lab_results, String> {

}