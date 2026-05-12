package com.example.demo.service;

import com.example.demo.entity.Doctors;
import com.example.demo.entity.Staff;
import com.example.demo.repository.DoctorsRepository;
import com.example.demo.repository.NursesRepository;
import com.example.demo.repository.StaffPayrollRepository;
import com.example.demo.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {
    @Autowired
    private StaffRepository staffRepo;
    @Autowired private DoctorsRepository doctorRepo;
    @Autowired private NursesRepository nurseRepo;
    @Autowired private StaffPayrollRepository payrollRepo;

    public List<Staff> getAllStaff() { return staffRepo.findAll(); }

    public Optional<Staff> getStaffById(String id) {
        return staffRepo.findById(id);
    }

    public Staff saveStaff(Staff staff) {
        return staffRepo.save(staff);
    }

    public Staff updateStaff(String id, Staff staff) {
        return staffRepo.findById(id).map(existing -> {
            existing.setName(staff.getName());
            existing.setRole(staff.getRole());
            existing.setContact(staff.getContact());
            existing.setHireDate(staff.getHireDate());
            return staffRepo.save(existing);
        }).orElse(null);
    }

    public void delete(String id) {
        staffRepo.deleteById(id);
    }

    public Doctors getDoctorDetails(String doctorId) {
        return doctorRepo.findById(doctorId).orElse(null);
    }
}