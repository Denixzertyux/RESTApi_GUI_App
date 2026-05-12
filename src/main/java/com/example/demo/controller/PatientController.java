package com.example.demo.controller;

import com.example.demo.entity.Patients;
import com.example.demo.entity.Medical_records;
import com.example.demo.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*") //
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    public List<Patients> getAll() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patients> getById(@PathVariable String id) {
        return patientService.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); //
    }

    @GetMapping("/{id}/history")
    public List<Medical_records> getHistory(@PathVariable String id) {
        return patientService.getPatientHistory(id);
    }

    @PostMapping
    public Patients add(@RequestBody Patients patient) {
        return patientService.savePatient(patient); //
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patients> update(@PathVariable String id, @RequestBody Patients patient) {
        Patients updated = patientService.updatePatient(id, patient);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build(); //
    }
}