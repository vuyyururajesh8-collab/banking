package com.banking.backed.admin.service;

import com.banking.backed.admin.entity.Account;
import com.banking.backed.admin.dto.AccountRequest;

import java.util.List;

public interface AccountService {

    Account createAccount(AccountRequest request);

    Account getAccount(String accountNumber);

    List<Account> getAllAccounts();

    void deleteAccount(Long id);
}