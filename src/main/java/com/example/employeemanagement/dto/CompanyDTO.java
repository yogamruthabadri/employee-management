package com.example.employeemanagement.dto;

public class CompanyDTO {

    private Long id;
    private String companyName;
    private String location;

    public CompanyDTO() {
    }

    public CompanyDTO(Long id, String companyName, String location) {
        this.id = id;
        this.companyName = companyName;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}