package com.banking.backed.admin.dto;

import com.banking.backed.admin.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminResponse {

    private Long adminId;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String mobileNumber;
    private Role role;
    private Boolean active;
}
