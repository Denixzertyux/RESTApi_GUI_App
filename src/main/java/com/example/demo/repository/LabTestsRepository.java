package com.example.demo.repository;

import com.example.demo.entity.Lab_tests;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LabTestsRepository extends MongoRepository<Lab_tests, String> {

}