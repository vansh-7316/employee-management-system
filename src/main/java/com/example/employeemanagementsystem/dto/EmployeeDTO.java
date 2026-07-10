package com.example.employeemanagementsystem.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
        "id",
        "firstName",
        "lastName",
        "email",
        "department",
        "salary"
})
@Data
public class EmployeeDTO {



    private Long id;


    @NotBlank(message = "First name is required")
    private String firstName;


    @NotBlank(message = "Last name is required")
    private String lastName;



    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;



    @NotBlank(message = "Department is required")
    private String department;



    @Positive(message = "Salary must be positive")
    private Double salary;

}