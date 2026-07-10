package com.example.employeemanagementsystem.controller;


import com.example.employeemanagementsystem.entity.Employee;
import com.example.employeemanagementsystem.service.EmployeeService;


import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/employees")
public class EmployeeController {



    private final EmployeeService employeeService;


    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }





    @PostMapping
    public ResponseEntity<Employee> addEmployee(
            @Valid @RequestBody Employee employee
    ){

        return ResponseEntity.ok(
                employeeService.addEmployee(employee)
        );
    }







    @GetMapping
    public ResponseEntity<Page<Employee>> getAllEmployees(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String direction

    ){

        return ResponseEntity.ok(

                employeeService.getAllEmployees(
                        page,
                        size,
                        sortBy,
                        direction
                )

        );
    }








    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id
    ){

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id)
        );
    }







    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(

            @PathVariable Long id,

            @Valid @RequestBody Employee employee

    ){

        return ResponseEntity.ok(

                employeeService.updateEmployee(
                        id,
                        employee
                )

        );
    }








    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(

            @PathVariable Long id

    ){

        employeeService.deleteEmployee(id);


        return ResponseEntity.ok(
                "Employee deleted successfully"
        );
    }








    @GetMapping("/search")
    public ResponseEntity<Page<Employee>> searchEmployee(

            @RequestParam String keyword,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "2") int size

    ){

        return ResponseEntity.ok(

                employeeService.searchEmployee(
                        keyword,
                        page,
                        size
                )

        );

    }

}