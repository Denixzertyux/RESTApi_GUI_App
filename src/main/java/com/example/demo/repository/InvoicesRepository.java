package com.example.demo.repository;

import com.example.demo.entity.Invoices;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoicesRepository extends MongoRepository<Invoices, String> {

}