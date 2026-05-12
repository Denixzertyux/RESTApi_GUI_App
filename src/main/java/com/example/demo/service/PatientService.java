package com.example.demo.service;

import com.example.demo.entity.Medical_records;
import com.example.demo.entity.Patients;
import com.example.demo.repository.AdmissionsRepository;
import com.example.demo.repository.LabResultsRepository;
import com.example.demo.repository.MedicalRecordsRepository;
import com.example.demo.repository.PatientsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    @Autowired private PatientsRepository patientRepo;
    @Autowired private MedicalRecordsRepository medicalRecordRepo;
    @Autowired private AdmissionsRepository admissionRepo;
    @Autowired private LabResultsRepository labResultRepo;

    public List<Patients> getAllPatients() {
        return patientRepo.findAll();
    }

    // NEW: This fixes the red error in your Controller for getPatientById
    public Optional<Patients> getPatientById(String id) {
        return patientRepo.findById(id);
    }

    public Patients savePatient(Patients p) {
        return patientRepo.save(p);
    }

    // NEW: This fixes the red error in your Controller for deletePatient
    public void deletePatient(String id) {
        patientRepo.deleteById(id);
    }

    public Patients updatePatient(String id, Patients patient) {
        return patientRepo.findById(id).map(existing -> {
            existing.setName(patient.getName());
            existing.setDob(patient.getDob());
            existing.setGender(patient.getGender());
            existing.setContact(patient.getContact());
            existing.setAddress(patient.getAddress());
            return patientRepo.save(existing);
        }).orElse(null);
    }

    public List<Medical_records> getPatientHistory(String patientId) {
        return medicalRecordRepo.findByIdPatientId(patientId);
    }
}
