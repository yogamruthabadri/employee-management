package com.example.employeemanagement.repository;

import com.example.employeemanagement.entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaryRepository extends JpaRepository<Salary, Long> {
}