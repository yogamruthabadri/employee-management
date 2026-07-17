<<<<<<< HEAD
package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/salaries")
public class SalaryController {

    @Autowired
    private SalaryService salaryService;

    @PostMapping("/{employeeId}")
    public Salary saveSalary(@PathVariable Long employeeId,
                             @RequestBody Salary salary) {
        return salaryService.saveSalary(employeeId, salary);
    }

    @GetMapping
    public List<Salary> getAllSalary() {
        return salaryService.getAllSalary();
    }

    @GetMapping("/{id}")
    public Optional<Salary> getSalaryById(@PathVariable Long id) {
        return salaryService.getSalaryById(id);
    }

    @PutMapping("/{id}")
    public Salary updateSalary(@PathVariable Long id,
                               @RequestBody Salary salary) {
        return salaryService.updateSalary(id, salary);
    }

    @DeleteMapping("/{id}")
    public String deleteSalary(@PathVariable Long id) {
        salaryService.deleteSalary(id);
        return "Salary deleted successfully";
    }
=======
package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/salaries")
public class SalaryController {

    @Autowired
    private SalaryService salaryService;

    @PostMapping("/{employeeId}")
    public Salary saveSalary(@PathVariable Long employeeId,
                             @RequestBody Salary salary) {
        return salaryService.saveSalary(employeeId, salary);
    }

    @GetMapping
    public List<Salary> getAllSalary() {
        return salaryService.getAllSalary();
    }

    @GetMapping("/{id}")
    public Optional<Salary> getSalaryById(@PathVariable Long id) {
        return salaryService.getSalaryById(id);
    }

    @PutMapping("/{id}")
    public Salary updateSalary(@PathVariable Long id,
                               @RequestBody Salary salary) {
        return salaryService.updateSalary(id, salary);
    }

    @DeleteMapping("/{id}")
    public String deleteSalary(@PathVariable Long id) {
        salaryService.deleteSalary(id);
        return "Salary deleted successfully";
    }
>>>>>>> 16dc1c6055b52b936cbf1f5eea155d7217ba0c0c
}