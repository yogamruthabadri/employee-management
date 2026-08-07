package com.example.employeemanagement.dto;

public class SalaryResponseDTO {

    private Long id;
    private Integer basicSalary;
    private Integer hra;
    private Integer specialAllowance;
    private Integer performanceBonus;
    private Integer pf;
    private Integer professionalTax;
    private Integer incomeTax;
    private Integer totalSalary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(Integer basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Integer getHra() {
        return hra;
    }

    public void setHra(Integer hra) {
        this.hra = hra;
    }

    public Integer getSpecialAllowance() {
        return specialAllowance;
    }

    public void setSpecialAllowance(Integer specialAllowance) {
        this.specialAllowance = specialAllowance;
    }

    public Integer getPerformanceBonus() {
        return performanceBonus;
    }

    public void setPerformanceBonus(Integer performanceBonus) {
        this.performanceBonus = performanceBonus;
    }

    public Integer getPf() {
        return pf;
    }

    public void setPf(Integer pf) {
        this.pf = pf;
    }

    public Integer getProfessionalTax() {
        return professionalTax;
    }

    public void setProfessionalTax(Integer professionalTax) {
        this.professionalTax = professionalTax;
    }

    public Integer getIncomeTax() {
        return incomeTax;
    }

    public void setIncomeTax(Integer incomeTax) {
        this.incomeTax = incomeTax;
    }

    public Integer getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(Integer totalSalary) {
        this.totalSalary = totalSalary;
    }
}