package com.banking.backed.customer.service;

import com.banking.backed.customer.dto.*;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    CustomerResponse getCustomer(Long customerId);

    CustomerResponse getCustomerByEmail(String email);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long customerId, CustomerUpdateRequest request);

    void deleteCustomer(Long customerId);
}
