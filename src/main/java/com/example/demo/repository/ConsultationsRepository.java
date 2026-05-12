package com.example.demo.repository;

import com.example.demo.entity.Consultations;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsultationsRepository extends MongoRepository<Consultations, String> {

}