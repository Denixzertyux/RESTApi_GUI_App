package com.example.demo.repository;

import com.example.demo.entity.Staff_payroll;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffPayrollRepository extends MongoRepository<Staff_payroll, String> {

}