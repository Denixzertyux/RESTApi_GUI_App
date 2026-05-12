package com.example.demo.repository;

import com.example.demo.entity.Wards;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WardsRepository extends MongoRepository<Wards, String> {

}