package com.retailer.demoProject.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.retailer.demoProject.entity.Customer;

public interface TransactionRepository extends CrudRepository<Customer, Integer>{

    List<Customer> findByCustomerId(Integer customerId);
}
