package com.banking.backed.admin.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class AccountResponse {

    private Long accountId;

    private String accountNumber;

    private String accountType;

    private BigDecimal balance;

    private String customerName;

    private Boolean active;
}