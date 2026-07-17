<<<<<<< HEAD
package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.SalaryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalaryService {

    @Autowired
    private SalaryRepository salaryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Salary saveSalary(Long employeeId, Salary salary) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        salary.setEmployee(employee);

        return salaryRepository.save(salary);
    }

    public List<Salary> getAllSalary() {
        return salaryRepository.findAll();
    }

    public Optional<Salary> getSalaryById(Long id) {
        return salaryRepository.findById(id);
    }

    public Salary updateSalary(Long id, Salary salaryDetails) {

        Salary salary = salaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salary not found"));

        salary.setBasicSalary(salaryDetails.getBasicSalary());
        salary.setBonus(salaryDetails.getBonus());

        return salaryRepository.save(salary);
    }

    public void deleteSalary(Long id) {
        salaryRepository.deleteById(id);
    }
=======
package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.SalaryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalaryService {

    @Autowired
    private SalaryRepository salaryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Salary saveSalary(Long employeeId, Salary salary) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        salary.setEmployee(employee);

        return salaryRepository.save(salary);
    }

    public List<Salary> getAllSalary() {
        return salaryRepository.findAll();
    }

    public Optional<Salary> getSalaryById(Long id) {
        return salaryRepository.findById(id);
    }

    public Salary updateSalary(Long id, Salary salaryDetails) {

        Salary salary = salaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salary not found"));

        salary.setBasicSalary(salaryDetails.getBasicSalary());
        salary.setBonus(salaryDetails.getBonus());

        return salaryRepository.save(salary);
    }

    public void deleteSalary(Long id) {
        salaryRepository.deleteById(id);
    }
>>>>>>> 16dc1c6055b52b936cbf1f5eea155d7217ba0c0c
}