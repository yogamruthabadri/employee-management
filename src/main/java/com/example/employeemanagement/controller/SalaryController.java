package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.service.SalaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salaries")
public class SalaryController {

    private final SalaryService salaryService;


    public SalaryController(SalaryService salaryService) {
        this.salaryService = salaryService;
    }


    @PostMapping("/employee/{employeeId}")
    public ResponseEntity<Salary> createSalary(
            @PathVariable Long employeeId,
            @RequestBody Salary salary) {

        return ResponseEntity.ok(
                salaryService.createSalary(employeeId, salary)
        );
    }


    @GetMapping
    public ResponseEntity<List<Salary>> getAllSalary() {

        return ResponseEntity.ok(
                salaryService.getAllSalary()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<Salary> getSalaryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                salaryService.getSalaryById(id)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<Salary> updateSalary(
            @PathVariable Long id,
            @RequestBody Salary salary) {

        return ResponseEntity.ok(
                salaryService.updateSalary(id, salary)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSalary(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                salaryService.deleteSalary(id)
        );
    }
}