package com.banking.backed.customer.dto;

import jakarta.validation.constraints.Email;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerUpdateRequest {

    private String firstName;

    private String lastName;

    @Email(message = "Email must be valid")
    private String email;

    private String mobileNumber;

    private Boolean active;
}
