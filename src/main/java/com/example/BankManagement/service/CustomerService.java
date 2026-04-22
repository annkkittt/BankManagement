package com.example.BankManagement.service;

import com.example.BankManagement.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService{

    Customer register(Customer customer);
    Optional<Customer> findById(Integer customerId);
    List<Customer> findAll();
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByPhoneNo(String phoneNo);

}
