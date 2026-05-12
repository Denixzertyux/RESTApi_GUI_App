package com.example.demo.repository;

import com.example.demo.entity.Insurance_providers;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsuranceProvidersRepository extends MongoRepository<Insurance_providers, String> {

}