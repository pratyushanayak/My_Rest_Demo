package com.restdemo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="employee77")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;
}
