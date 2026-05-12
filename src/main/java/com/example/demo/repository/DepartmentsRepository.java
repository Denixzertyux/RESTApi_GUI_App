package com.example.demo.repository;

import com.example.demo.entity.Departments;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentsRepository extends MongoRepository<Departments, String> {

}