package com.example.employeemanagementsystem.repository;


import com.example.employeemanagementsystem.entity.Employee;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {


    Page<Employee>
    findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName,
            String lastName,
            Pageable pageable
    );

}