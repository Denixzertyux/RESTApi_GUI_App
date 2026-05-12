package com.example.demo.controller;

import com.example.demo.entity.Medications;
import com.example.demo.service.PharmacyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pharmacy")
@CrossOrigin(origins = "*") //
public class PharmacyController {

    @Autowired
    private PharmacyService pharmacyService;

    @GetMapping("/inventory")
    public List<Medications> getInventory() {
        return pharmacyService.getAll();
    }

    @GetMapping("/inventory/{id}")
    public ResponseEntity<Medications> getMedicationById(@PathVariable String id) {
        return pharmacyService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/inventory/low")
    public List<Medications> getLowStock() {
        return pharmacyService.getLowStockMeds();
    }

    @PostMapping("/inventory")
    public Medications addMedication(@RequestBody Medications medication) {
        return pharmacyService.saveMedication(medication);
    }

    @PutMapping("/inventory/{id}/stock")
    public ResponseEntity<Medications> updateStock(@PathVariable String id, @RequestParam int amount) {
        Medications updated = pharmacyService.updateStock(id, amount);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PutMapping("/inventory/{id}")
    public ResponseEntity<Medications> updateMedication(@PathVariable String id, @RequestBody Medications medication) {
        Medications updated = pharmacyService.updateMedication(id, medication);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/inventory/{id}")
    public ResponseEntity<Void> deleteMedication(@PathVariable String id) {
        pharmacyService.deleteMedication(id);
        return ResponseEntity.noContent().build();
    }
}