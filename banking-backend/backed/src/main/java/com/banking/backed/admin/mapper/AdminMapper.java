package com.banking.backed.admin.mapper;

import com.banking.backed.admin.dto.AdminRequest;
import com.banking.backed.admin.dto.AdminResponse;
import com.banking.backed.admin.entity.Admin;
import com.banking.backed.admin.enums.Role;

public final class AdminMapper {

    private AdminMapper() {
    }

    public static Admin toEntity(AdminRequest request, String encodedPassword) {
        Role role = request.getRole() == null ? Role.ROLE_ADMIN : request.getRole();

        return Admin.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(encodedPassword)
                .mobileNumber(request.getMobileNumber())
                .role(role)
                .active(true)
                .build();
    }

    public static AdminResponse toResponse(Admin admin) {
        return AdminResponse.builder()
                .adminId(admin.getAdminId())
                .firstName(admin.getFirstName())
                .lastName(admin.getLastName())
                .email(admin.getEmail())
                .username(admin.getUsername())
                .mobileNumber(admin.getMobileNumber())
                .role(admin.getRole())
                .active(admin.getActive())
                .build();
    }
}
