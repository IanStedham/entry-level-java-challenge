package com.challenge.api.controller;

import java.util.ArrayList;

import com.challenge.api.model.Employee;

import java.util.List;
import java.util.UUID;
import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    /* 
    NOTE: 
        I ran into several compilation issues with gradlew that I was not able to resolve, so the final version of my code has not
        been tested. I supspect the compilation issues occured from me trying to run it with Git Bash. I attempted to make the code
        as realistic as possible while putting my assumptions for how certain components work in the comments of the function.
    */


    private EmployeeService employeeService;

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    public Employee getEmployeeByUuid(UUID uuid) {
        return employeeService.getEmployeeByUuid(uuid);
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    public Employee createEmployee(@RequestBody UUID id, String firstName, String lastName, int salary, String jobTitle, int age, String email, Instant hireDate) {
        // Here I assume the requestBody contains the needed employeed details as seperate variables
        return employeeService.createEmployee(id, firstName, lastName, salary, jobTitle, age, email, hireDate);
    }
}
