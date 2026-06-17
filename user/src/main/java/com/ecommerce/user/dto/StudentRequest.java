package com.ecommerce.user.dto;

import com.ecommerce.user.model.UserRole;
import lombok.Data;

@Data
public class StudentRequest {
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private UserRole userRole = UserRole.STUDENT;
    private AddressDTO address;
}
