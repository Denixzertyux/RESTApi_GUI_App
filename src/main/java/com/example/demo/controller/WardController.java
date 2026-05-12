package com.example.demo.controller;

import com.example.demo.entity.Wards;
import com.example.demo.repository.WardsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wards")
@CrossOrigin(origins = "*")
public class WardController {

    @Autowired
    private WardsRepository wardRepo;

    @GetMapping
    public List<Wards> getAll() {
        return wardRepo.findAll();
    }

    @PostMapping
    public Wards create(@RequestBody Wards ward) {
        return wardRepo.save(ward);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Wards> update(@PathVariable String id, @RequestBody Wards ward) {
        return wardRepo.findById(id).map(existing -> {
            existing.setWardType(ward.getWardType());
            existing.setCapacity(ward.getCapacity());
            return ResponseEntity.ok(wardRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        wardRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}