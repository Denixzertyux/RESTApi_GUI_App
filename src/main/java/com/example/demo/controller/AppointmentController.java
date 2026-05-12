package com.example.demo.controller;

import com.example.demo.entity.Appointments;
import com.example.demo.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*") //
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public List<Appointments> getAll() {
        return appointmentService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointments> getById(@PathVariable String id) {
        return appointmentService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/schedule")
    public Appointments create(@RequestBody Appointments appt) {
        return appointmentService.schedule(appt); //
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointments> update(@PathVariable String id, @RequestBody Appointments appointment) {
        Appointments updated = appointmentService.updateAppointment(id, appointment);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable String id) {
        appointmentService.delete(id);
        return ResponseEntity.noContent().build(); //
    }
}