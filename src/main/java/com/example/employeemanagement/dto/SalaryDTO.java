package com.example.employeemanagement.dto;

public class SalaryDTO {

    private Long id;
    private Double basicSalary;
    private Double bonus;
    private Double totalSalary;

    public SalaryDTO() {
    }

    public SalaryDTO(Long id, Double basicSalary, Double bonus, Double totalSalary) {
        this.id = id;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.totalSalary = totalSalary;
    }

    public Long getId() {
        return id;
    }

    public Double getBasicSalary() {
        return basicSalary;
    }

    public Double getBonus() {
        return bonus;
    }

    public Double getTotalSalary() {
        return totalSalary;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setBasicSalary(Double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setBonus(Double bonus) {
        this.bonus = bonus;
    }

    public void setTotalSalary(Double totalSalary) {
        this.totalSalary = totalSalary;
    }
}