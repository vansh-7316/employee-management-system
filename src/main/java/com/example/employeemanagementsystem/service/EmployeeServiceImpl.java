package com.example.employeemanagementsystem.service;


import com.example.employeemanagementsystem.entity.Employee;
import com.example.employeemanagementsystem.exception.EmployeeNotFoundException;
import com.example.employeemanagementsystem.repository.EmployeeRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;


@Service
public class EmployeeServiceImpl implements EmployeeService {


    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);


    private final EmployeeRepository employeeRepository;


    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }



    @Override
    public Employee addEmployee(Employee employee) {

        logger.info("Adding new employee");

        return employeeRepository.save(employee);
    }



    @Override
    public Page<Employee> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction
    ){

        Sort sort;


        if(direction.equalsIgnoreCase("desc")){

            sort = Sort.by(sortBy).descending();

        }else{

            sort = Sort.by(sortBy).ascending();

        }


        Pageable pageable =
                PageRequest.of(page,size,sort);


        return employeeRepository.findAll(pageable);
    }





    @Override
    public Employee getEmployeeById(Long id) {


        logger.info(
                "Fetching employee with id {}",
                id
        );


        return employeeRepository.findById(id)
                .orElseThrow(
                        () -> new EmployeeNotFoundException(
                                "Employee not found with id " + id
                        )
                );
    }






    @Override
    public Employee updateEmployee(
            Long id,
            Employee employee
    ){


        Employee existing =
                employeeRepository.findById(id)
                        .orElseThrow(
                                () -> new EmployeeNotFoundException(
                                        "Employee not found with id " + id
                                )
                        );


        existing.setFirstName(
                employee.getFirstName()
        );


        existing.setLastName(
                employee.getLastName()
        );


        existing.setEmail(
                employee.getEmail()
        );


        existing.setDepartment(
                employee.getDepartment()
        );


        existing.setSalary(
                employee.getSalary()
        );


        return employeeRepository.save(existing);
    }





    @Override
    public void deleteEmployee(Long id){

        employeeRepository.deleteById(id);

    }






    @Override
    public Page<Employee> searchEmployee(
            String keyword,
            int page,
            int size
    ){

        Pageable pageable =
                PageRequest.of(page,size);


        return employeeRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                );
    }


}