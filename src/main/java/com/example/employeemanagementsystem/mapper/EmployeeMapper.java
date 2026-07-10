package com.example.employeemanagementsystem.mapper;


import com.example.employeemanagementsystem.dto.EmployeeDTO;
import com.example.employeemanagementsystem.entity.Employee;


public class EmployeeMapper {



    public static EmployeeDTO toDTO(Employee employee){


        EmployeeDTO dto = new EmployeeDTO();


        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());


        return dto;
    }





    public static Employee toEntity(EmployeeDTO dto){


        Employee employee = new Employee();


        employee.setId(dto.getId());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());


        return employee;
    }



}