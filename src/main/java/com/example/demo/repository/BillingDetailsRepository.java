package com.example.demo.repository;

import com.example.demo.entity.Billing_details;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillingDetailsRepository extends MongoRepository<Billing_details, String> {

}
