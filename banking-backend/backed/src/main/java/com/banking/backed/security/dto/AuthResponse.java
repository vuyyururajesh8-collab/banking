package com.banking.backed.security.dto;

import com.banking.backed.admin.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;
    private String tokenType;
    private Long adminId;
    private String username;
    private Role role;
}
