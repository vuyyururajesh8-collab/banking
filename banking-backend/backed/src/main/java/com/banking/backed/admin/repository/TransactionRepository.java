package com.banking.backed.admin.repository;

import com.banking.backed.admin.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountAccountNumber(String accountNumber);
}