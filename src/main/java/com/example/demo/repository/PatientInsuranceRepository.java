package com.example.demo.repository;

import com.example.demo.entity.Patient_insurance;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientInsuranceRepository extends MongoRepository<Patient_insurance, String> {

}