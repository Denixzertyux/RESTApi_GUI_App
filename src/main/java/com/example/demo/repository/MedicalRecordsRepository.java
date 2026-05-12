package com.example.demo.repository;

import com.example.demo.entity.Medical_records;
import com.example.demo.entity.MedicalRecordId; // Import your custom ID class
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalRecordsRepository extends MongoRepository<Medical_records, MedicalRecordId> {

    List<Medical_records> findByIdPatientId(String patientId);

    List<Medical_records> findByDoctorId(String doctorId);
}