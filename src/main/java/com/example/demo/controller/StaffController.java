package com.example.demo.controller;

import com.example.demo.entity.Staff;
import com.example.demo.entity.Doctors;
import com.example.demo.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins = "*") //
public class StaffController {

    @Autowired
    private StaffService staffService;

    @GetMapping
    public List<Staff> getAll() {
        return staffService.getAllStaff();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Staff> getById(@PathVariable String id) {
        return staffService.getStaffById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/doctors/{id}")
    public ResponseEntity<Doctors> getDoctor(@PathVariable String id) {
        Doctors doc = staffService.getDoctorDetails(id);
        return doc != null ? ResponseEntity.ok(doc) : ResponseEntity.notFound().build(); //
    }

    @PostMapping
    public Staff create(@RequestBody Staff staff) {
        return staffService.saveStaff(staff);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Staff> update(@PathVariable String id, @RequestBody Staff staff) {
        Staff updatedStaff = staffService.updateStaff(id, staff);
        return updatedStaff != null ? ResponseEntity.ok(updatedStaff) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeStaff(@PathVariable String id) {
        staffService.delete(id);
        return ResponseEntity.noContent().build(); //
    }
}