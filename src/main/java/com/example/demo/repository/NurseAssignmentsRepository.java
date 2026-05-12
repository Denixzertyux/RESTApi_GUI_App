package com.example.demo.repository;

import com.example.demo.entity.Nurse_assignments;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NurseAssignmentsRepository extends MongoRepository<Nurse_assignments, String> {

}