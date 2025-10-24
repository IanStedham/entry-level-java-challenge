package com.challenge.api.controller;

import java.util.ArrayList;

import com.challenge.api.model.EmployeeImplementation;
import com.challenge.api.model.Employee;

import java.util.List;
import java.util.UUID;
import java.time.Instant;

import org.apache.logging.log4j.CloseableThreadContext;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private List<Employee> allEmployees = new ArrayList<>();
    
    public EmployeeService() {
        //I couldn't figure out where to pull data from so I generate mock data here in order to complete the Control Layer
        Employee employee1 = new EmployeeImplementation(id = UUID.randomUUID(), firstName = "John", lastName = "Smith", 
                salary = 80000, jobTitle = "Engineer", age = 40, email = "jonhsmith@gmail.com", hireDate = Instant.now());
        Employee employee2 = new EmployeeImplementation(id = UUID.randomUUID(), firstName = "Mary", lastName = "Harrison", 
                salary = 100000, jobTitle = "Manager", age = 45, email = "maryharrison@gmail.com", hireDate = Instant.now());
        allEmployees.add(employee1);
        allEmployees.add(employee2);
    }

    public List<Employee> getAllEmployees() {
        return allEmployees;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        for (int x = 0; x < allEmployees.size(); x++) {
            if (allEmployees.get(x).getUuid() == uuid) {
                return allEmployees.get(x)
            }
        }
        return null;
    }

    public Employee createEmployee(UUID id, String firstName, String lastName, int salary, String jobTitle, int age, String email, Instant hireDate) {
        Employee newEmployee = new EmployeeImplementation(id = id, firstName = firstName, lastName = lastName, 
                    jobTitle = jobTitle, age = age, email = email, hireDate = hireDate);
        allEmployees.add(newEmployee);
        return newEmployee;
    }
}