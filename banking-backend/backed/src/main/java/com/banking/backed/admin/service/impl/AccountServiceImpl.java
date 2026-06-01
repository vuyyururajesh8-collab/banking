package com.banking.backed.admin.service.impl;

import com.banking.backed.admin.dto.AccountRequest;
import com.banking.backed.admin.entity.Account;
import com.banking.backed.admin.entity.Customer;
import com.banking.backed.admin.repository.AccountRepository;
import com.banking.backed.admin.repository.CustomerAdminRepository;
import com.banking.backed.admin.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerAdminRepository customerRepository;

    @Override
    public Account createAccount(AccountRequest request) {

        Account account = new Account();

        account.setAccountNumber(UUID.randomUUID().toString());

        BigDecimal initialBalance = request.getInitialDeposit() == null
                ? BigDecimal.ZERO
                : request.getInitialDeposit();

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        account.setBalance(initialBalance);
        account.setAccountType(request.getAccountType());
        account.setCustomer(customer);
        account.setActive(true);

        return accountRepository.save(account);
    }

    @Override
    public Account getAccount(String accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account Not Found"));
    }

    @Override
    public List<Account> getAllAccounts() {

        return accountRepository.findAll();
    }

    @Override
    public void deleteAccount(Long id) {

        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account Not Found");
        }

        accountRepository.deleteById(id);
    }
}
