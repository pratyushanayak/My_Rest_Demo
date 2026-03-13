package com.restdemo.service;

import com.restdemo.dto.EmployeeDto;
import com.restdemo.entity.Employee;

import java.util.List;

public interface EmployeeServiceInterface {
    String addEmployee(EmployeeDto employee);
    List<EmployeeDto> findAllEmployees();
    EmployeeDto findEmployeeById(Long id);
    String deleteEmployeeById(Long id);
    String updateEmployee(EmployeeDto employee, Long id);

}
