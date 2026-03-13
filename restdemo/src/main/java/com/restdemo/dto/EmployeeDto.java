package com.restdemo.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class EmployeeDto {
        private String firstName;
        private String lastName;
        private String email;
        private String password;
        private String role;

}
