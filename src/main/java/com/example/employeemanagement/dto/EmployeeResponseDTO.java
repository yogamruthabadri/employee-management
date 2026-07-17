package com.example.employeemanagement.dto;

public class EmployeeResponseDTO {

    private Long id;
    private String name;
    private String department;
    private String email;
    private String phone;

    private CompanyDTO company;

    private SalaryDTO salary;

    public EmployeeResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public CompanyDTO getCompany() {
        return company;
    }

    public SalaryDTO getSalary() {
        return salary;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }

    public void setSalary(SalaryDTO salary) {
        this.salary = salary;
    }
}