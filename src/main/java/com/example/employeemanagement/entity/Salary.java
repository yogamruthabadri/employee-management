<<<<<<< HEAD
package com.example.employeemanagement.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double basicSalary;

    private Double bonus;

    private Double totalSalary;

    @OneToOne
    @JoinColumn(name = "employee_id")
    @JsonBackReference
    private Employee employee;

    public Salary() {
    }

    public Salary(Long id, Double basicSalary, Double bonus,
                  Double totalSalary, Employee employee) {
        this.id = id;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.totalSalary = totalSalary;
        this.employee = employee;
    }

    public Long getId() {
        return id;
    }

    public Double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(Double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Double getBonus() {
        return bonus;
    }

    public void setBonus(Double bonus) {
        this.bonus = bonus;
    }

    public Double getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(Double totalSalary) {
        this.totalSalary = totalSalary;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
=======
package com.example.employeemanagement.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double basicSalary;

    private Double bonus;

    private Double totalSalary;

    @OneToOne
    @JoinColumn(name = "employee_id")
    @JsonBackReference
    private Employee employee;

    public Salary() {
    }

    public Salary(Long id, Double basicSalary, Double bonus,
                  Double totalSalary, Employee employee) {
        this.id = id;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.totalSalary = totalSalary;
        this.employee = employee;
    }

    public Long getId() {
        return id;
    }

    public Double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(Double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Double getBonus() {
        return bonus;
    }

    public void setBonus(Double bonus) {
        this.bonus = bonus;
    }

    public Double getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(Double totalSalary) {
        this.totalSalary = totalSalary;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
>>>>>>> 16dc1c6055b52b936cbf1f5eea155d7217ba0c0c
}