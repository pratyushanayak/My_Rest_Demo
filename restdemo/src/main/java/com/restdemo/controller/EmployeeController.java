package com.restdemo.controller;

import com.restdemo.dto.ApiResponse;
import com.restdemo.dto.EmployeeDto;
import com.restdemo.service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    @Autowired
    private EmployeeServiceImpl employeeService;


    @PostMapping("/addemployee")
    public ResponseEntity<ApiResponse> createEmployee(@RequestBody EmployeeDto employee)
    {
        System.out.println("create employee called");
        String msg=employeeService.addEmployee(employee);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Employee added successfully");
        apiResponse.setStatus(201);
        apiResponse.setData(msg);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);


    }

    @GetMapping("/findallemployee")
    public ResponseEntity<ApiResponse> getAllEmployees()
    {
        List<EmployeeDto> employees=employeeService.findAllEmployees();
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Employee Fetched successfully");
        apiResponse.setStatus(200);
        apiResponse.setData(employees);
        System.out.println(apiResponse.getData());
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);

    }

    @GetMapping("/findbyid")
    public ResponseEntity<ApiResponse> getEmployeeById(@RequestParam("id") Long id)
    {
        EmployeeDto employeeById = employeeService.findEmployeeById(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Employee Fetched successfully with id "+id);
        apiResponse.setStatus(200);
        apiResponse.setData(employeeById);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);

    }

    @DeleteMapping("/deletebyid")
    public ResponseEntity<ApiResponse> deleteEmployeeById(@RequestParam("id") Long id)
    {
        String s = employeeService.deleteEmployeeById(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Employee deleted successfully");
        apiResponse.setStatus(200);
        apiResponse.setData(s);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

    @PutMapping("/updateemployee/{id}")
    public ResponseEntity<ApiResponse> updateEmployee(@PathVariable Long id,@RequestBody EmployeeDto employee){
        String msg=employeeService.updateEmployee(employee,id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Employee updated successfully");
        apiResponse.setStatus(200);
        apiResponse.setData(msg);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }


}
