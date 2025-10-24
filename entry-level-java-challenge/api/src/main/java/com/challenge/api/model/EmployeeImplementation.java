
package com.challenge.api.model;
import java.util.UUID;
import java.time.Instant;

public class EmployeeImplementation implements Employee {
    private UUID id;
    private String firstName;
    private String lastName;
    private int salary;
    private int age;
    private String jobTitle;
    private String email;
    private Instant hireDate;
    private Instant terminationDate = null;

    public EmployeeImplementation(UUID id, String firstName, String lastName, int salary, String jobTitle, int age, String email, Instant hireDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.jobTitle = jobTitle;
        this.email = email;
        this.hireDate = hireDate;
    }

    @Override
    public UUID getUuid() {
        return this.id;
    }

    @Override
    public void setUuid(UUID uuid) {
        this.id = uuid;
    }

    @Override
    public String getFirstName() {
        return this.firstName;
    }

    @Override
    public void setFirstName(String name) {
        this.firstName = name;
    }

    @Override
    public String getLastName() {
        return this.lastName;
    }

    @Override
    public void setLastName(String name) {
        this.lastName = name;
    }

    @Override
    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    @Override
    public void setFullName(String name) {
        String[] fullName = name.split(" ");
        this.firstName = fullName[0];
        this.lastName = fullName[1];
    }

    @Override
    public Integer getSalary() {
        return this.salary;
    }

    @Override
    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    @Override
    public Integer getAge() {
        return this.age;
    }

    @Override
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String getJobTitle() {
        return this.jobTitle;
    }

    @Override
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override
    public String getEmail() {
        return this.email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public Instant getContractHireDate() {
        return this.hireDate;
    }

    @Override
    public void setContractHireDate(Instant date) {
        this.hireDate = date;
    }

    @Override
    public Instant getContractTerminationDate() {
        return this.terminationDate;
    }

    @Override
    public void setContractTerminationDate(Instant date) {
        this.terminationDate = date;
    }
}