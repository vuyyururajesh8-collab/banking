package com.banking.backed.admin.service;

import com.banking.backed.admin.dto.TransferRequest;
import com.banking.backed.admin.dto.TransactionRequest;

public interface TransactionService {

    void deposit(TransactionRequest request);

    void withdraw(TransactionRequest request);

    void transfer(TransferRequest request);
}