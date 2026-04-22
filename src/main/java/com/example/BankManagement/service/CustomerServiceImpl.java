package com.example.BankManagement.service;

import com.example.BankManagement.entity.Customer;
import com.example.BankManagement.exception.ValidationErrors;
import com.example.BankManagement.repository.CustomerDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerDao customerRepository;

    @Override
    public Customer register(Customer customer){

        if(customer.getName()==null || customer.getName().trim().isEmpty ()){
            throw new ValidationErrors("Name cannot be empty");
        }

        if(customer.getEmail()==null || customer.getEmail().trim().isEmpty()){
            throw new ValidationErrors("Email cannot be empty");
        }

        if(customer.getPhoneNo()==null || customer.getPhoneNo().trim().isEmpty()){
            throw new ValidationErrors("Phone Number cannot be empty");
        }

        String email = customer.getEmail();
        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+\\.(com|in|org|net)$")){
            throw new ValidationErrors("Invalid email format");
        }

        String phone = customer.getPhoneNo();
        if(!phone.matches("^[6-9][0-9]{9}$")){
            throw new ValidationErrors("Invalid phone number");
        }

        if(customerRepository.findByEmail(customer.getEmail()).isPresent()){
            throw new ValidationErrors("Email already exists");
        }

        if(customerRepository.findByPhoneNo(customer.getPhoneNo()).isPresent()){
            throw new ValidationErrors("Phone Number already exists");
        }

        return customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> findById(Integer customerId){
        return customerRepository.findById(customerId);
    }

    @Override
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }

    public Optional<Customer> findByEmail(String email){
        return customerRepository.findByEmail(email);
    }

    public Optional<Customer> findByPhoneNo(String phoneNo){
        return customerRepository.findByPhoneNo(phoneNo);
    }
}