package com.example.employeemanagementsystem.service;


import com.example.employeemanagementsystem.entity.Employee;
import org.springframework.data.domain.Page;


public interface EmployeeService {


    Employee addEmployee(Employee employee);


    Page<Employee> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction
    );


    Employee getEmployeeById(Long id);


    Employee updateEmployee(
            Long id,
            Employee employee
    );


    void deleteEmployee(Long id);


    // SEARCH
    Page<Employee> searchEmployee(
            String keyword,
            int page,
            int size
    );


}