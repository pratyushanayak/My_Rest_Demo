package com.restdemo.service;

import com.fasterxml.jackson.databind.util.BeanUtil;
import com.restdemo.dto.EmployeeDto;
import com.restdemo.entity.Employee;
import com.restdemo.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service

public class EmployeeServiceImpl implements EmployeeServiceInterface{
    @Autowired
    private EmployeeRepository employeeRepository;


    @Override
    public String addEmployee(EmployeeDto employee) {
        Employee employeeEntity = new Employee();
        BeanUtils.copyProperties(employee, employeeEntity);
        employeeRepository.save(employeeEntity);
        return "Employee added successfully with id: " + employeeEntity.getId();
    }

    @Override
    public List<EmployeeDto> findAllEmployees() {
        List<EmployeeDto> employeesDto = new ArrayList<>();
        List<Employee> employees=employeeRepository.findAll();
        for (Employee employee : employees) {

            EmployeeDto dto = new EmployeeDto();
            BeanUtils.copyProperties(employee, dto);

            employeesDto.add(dto);
        }
        return employeesDto;
    }

    @Override
    public EmployeeDto findEmployeeById(Long id) {
        EmployeeDto employeeDto = new EmployeeDto();
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
        BeanUtils.copyProperties(employee, employeeDto);
        return employeeDto;
    }

    @Override
    public String deleteEmployeeById(Long id) {
    employeeRepository.deleteById(id);
    return "Employee deleted successfully with id: " + id;
    }

    @Override
    public String updateEmployee(EmployeeDto employee, Long id) {

        Employee employeeEntity = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));

        BeanUtils.copyProperties(employee, employeeEntity, "id");

        employeeRepository.save(employeeEntity);
        System.out.println("pratyusha");


        return "Employee updated successfully with id: " + employeeEntity.getId();
    }


    //adding comment with me
}
