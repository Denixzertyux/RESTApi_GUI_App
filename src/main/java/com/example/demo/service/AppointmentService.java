package com.example.demo.service;

import com.example.demo.entity.Appointments;
import com.example.demo.repository.AppointmentsRepository;
import com.example.demo.repository.ConsultationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentsRepository appointmentRepo;
    @Autowired private ConsultationsRepository consultationRepo;

    public List<Appointments> getAll() {
        return appointmentRepo.findAll();
    }

    public Optional<Appointments> getById(String id) {
        return appointmentRepo.findById(id);
    }

    public Appointments schedule(Appointments appt) {
        appt.setStatus("Scheduled");
        return appointmentRepo.save(appt);
    }

    public Appointments updateAppointment(String id, Appointments appointment) {
        return appointmentRepo.findById(id).map(existing -> {
            existing.setPatientId(appointment.getPatientId());
            existing.setDoctorId(appointment.getDoctorId());
            existing.setDate(appointment.getDate());
            existing.setStatus(appointment.getStatus());
            return appointmentRepo.save(existing);
        }).orElse(null);
    }

    public void delete(String id) {
        appointmentRepo.deleteById(id);
    }
}