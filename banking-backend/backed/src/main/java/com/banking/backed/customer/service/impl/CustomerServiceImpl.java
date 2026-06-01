package com.banking.backed.customer.service.impl;

import com.banking.backed.customer.dto.*;
import com.banking.backed.customer.entity.Customer;
import com.banking.backed.customer.exception.*;
import com.banking.backed.customer.mapper.CustomerMapper;
import com.banking.backed.customer.repository.CustomerRepository;
import com.banking.backed.customer.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        validateEmailIsUnique(request.getEmail(), null);
        validateMobileNumberIsUnique(request.getMobileNumber(), null);

        Customer customer = customerRepository.save(CustomerMapper.toEntity(request));
        return CustomerMapper.toResponse(customer);
    }

    @Override
    public CustomerResponse getCustomer(Long customerId) {
        return CustomerMapper.toResponse(findCustomer(customerId));
    }

    @Override
    public CustomerResponse getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with email: " + email));
        return CustomerMapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerMapper::toResponse)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerUpdateRequest request) {
        Customer customer = findCustomer(customerId);

        validateEmailIsUnique(request.getEmail(), customerId);
        validateMobileNumberIsUnique(request.getMobileNumber(), customerId);

        if (request.getFirstName() != null) {
            customer.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            customer.setLastName(request.getLastName());
        }
        if (request.getEmail() != null) {
            customer.setEmail(request.getEmail());
        }
        if (request.getMobileNumber() != null) {
            customer.setMobileNumber(request.getMobileNumber());
        }
        if (request.getActive() != null) {
            customer.setActive(request.getActive());
        }

        return CustomerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    public void deleteCustomer(Long customerId) {
        Customer customer = findCustomer(customerId);
        customerRepository.delete(customer);
    }

    private Customer findCustomer(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));
    }

    private void validateEmailIsUnique(String email, Long currentCustomerId) {
        if (email == null) {
            return;
        }

        customerRepository.findByEmail(email)
                .filter(customer -> !customer.getCustomerId().equals(currentCustomerId))
                .ifPresent(customer -> {
                    throw new CustomerAlreadyExistsException("Customer already exists with email: " + email);
                });
    }

    private void validateMobileNumberIsUnique(String mobileNumber, Long currentCustomerId) {
        if (mobileNumber == null) {
            return;
        }

        customerRepository.findByMobileNumber(mobileNumber)
                .filter(customer -> !customer.getCustomerId().equals(currentCustomerId))
                .ifPresent(customer -> {
                    throw new CustomerAlreadyExistsException(
                            "Customer already exists with mobile number: " + mobileNumber
                    );
                });
    }
}
