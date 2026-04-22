package com.example.BankManagement.controller;

import com.example.BankManagement.entity.Customer;
import com.example.BankManagement.exception.ResourceNotFound;
import com.example.BankManagement.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    public CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<Integer> register(@RequestBody Customer customer){
        Customer saved=customerService.register(customer);
        return ResponseEntity.ok(saved.getCustomerId());
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Customer>> list(){
        return ResponseEntity.ok(customerService.findAll());
    }

    @GetMapping("/{customerId}")
    public Customer get(@PathVariable Integer customerId){
        return customerService.findById(customerId)
                .orElseThrow(()->new ResourceNotFound("Customer with this id not found"));
    }
}
