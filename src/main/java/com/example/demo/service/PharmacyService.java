package com.example.demo.service;


import com.example.demo.entity.Medications;
import com.example.demo.repository.MedicationsRepository;
import com.example.demo.repository.PrescriptionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PharmacyService {
    @Autowired
    private MedicationsRepository medRepo;
    @Autowired private PrescriptionsRepository prescriptionRepo;

    public List<Medications> getAll() {
        return medRepo.findAll();
    }

    public Optional<Medications> getById(String id) {
        return medRepo.findById(id);
    }

    public List<Medications> getLowStockMeds() {
        return medRepo.findAll().stream()
                .filter(m -> m.getStockLevel() < 50)
                .collect(Collectors.toList());
    }

    public Medications saveMedication(Medications medication) {
        return medRepo.save(medication);
    }

    public Medications updateMedication(String id, Medications medication) {
        return medRepo.findById(id).map(existing -> {
            existing.setMedName(medication.getMedName());
            existing.setStockLevel(medication.getStockLevel());
            existing.setManufacturer(medication.getManufacturer());
            return medRepo.save(existing);
        }).orElse(null);
    }

    public Medications updateStock(String id, int amount) {
        return medRepo.findById(id).map(medication -> {
            medication.setStockLevel(medication.getStockLevel() + amount);
            return medRepo.save(medication);
        }).orElse(null);
    }

    public void deleteMedication(String id) {
        medRepo.deleteById(id);
    }
}