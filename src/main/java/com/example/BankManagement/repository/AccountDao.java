package com.example.BankManagement.repository;

import com.example.BankManagement.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountDao extends JpaRepository<Account, Long> {
}
