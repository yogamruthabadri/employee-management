package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.SalaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;

    public SalaryService(SalaryRepository salaryRepository,
                         EmployeeRepository employeeRepository) {
        this.salaryRepository = salaryRepository;
        this.employeeRepository = employeeRepository;
    }
    public Salary createSalary(Long employeeId, Salary salary) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id : " + employeeId)
                );

        salary.setEmployee(employee);
        employee.setSalary(salary);

        calculateTotalSalary(salary);

        Salary savedSalary = salaryRepository.save(salary);

        employeeRepository.save(employee);

        return savedSalary;
    }

    public List<Salary> getAllSalary() {
        return salaryRepository.findAll();
    }

    public Salary getSalaryById(Long id) {
        return salaryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Salary not found with id : " + id)
                );
    }

    public Salary updateSalary(Long id, Salary salaryDetails) {

        Salary salary = salaryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Salary not found with id : " + id)
                );

        salary.setBasicSalary(salaryDetails.getBasicSalary());
        salary.setHra(salaryDetails.getHra());
        salary.setSpecialAllowance(salaryDetails.getSpecialAllowance());
        salary.setPerformanceBonus(salaryDetails.getPerformanceBonus());
        salary.setPf(salaryDetails.getPf());
        salary.setProfessionalTax(salaryDetails.getProfessionalTax());
        salary.setIncomeTax(salaryDetails.getIncomeTax());

        calculateTotalSalary(salary);

        return salaryRepository.save(salary);
    }

    public String deleteSalary(Long id) {

        Salary salary = salaryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Salary not found with id : " + id)
                );

        Employee employee = salary.getEmployee();

        if (employee != null) {
            employee.setSalary(null);
            employeeRepository.save(employee);
        }

        salaryRepository.delete(salary);

        return "Salary deleted successfully";
    }

    private void calculateTotalSalary(Salary salary) {

        int totalSalary =
                salary.getBasicSalary()
                        + salary.getHra()
                        + salary.getSpecialAllowance()
                        + salary.getPerformanceBonus()
                        - salary.getPf()
                        - salary.getProfessionalTax()
                        - salary.getIncomeTax();

        salary.setTotalSalary(totalSalary);
    }
}