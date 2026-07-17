<<<<<<< HEAD
package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.CompanyDTO;
import com.example.employeemanagement.dto.EmployeeRequestDTO;
import com.example.employeemanagement.dto.EmployeeResponseDTO;
import com.example.employeemanagement.dto.SalaryDTO;
import com.example.employeemanagement.entity.Company;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.repository.CompanyRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CompanyRepository companyRepository;

    // Save Employee
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto) {

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setCompany(company);

        Salary salary = new Salary();
        salary.setBasicSalary(dto.getBasicSalary());
        salary.setBonus(dto.getBonus());
        salary.setTotalSalary(dto.getBasicSalary() + dto.getBonus());

        salary.setEmployee(employee);
        employee.setSalary(salary);

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToDTO(savedEmployee);
    }

    // Get All Employees
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Employee By Id
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return convertToDTO(employee);
    }

    // Update Employee
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        employee.setCompany(company);

        if (employee.getSalary() != null) {
            employee.getSalary().setBasicSalary(dto.getBasicSalary());
            employee.getSalary().setBonus(dto.getBonus());
            employee.getSalary().setTotalSalary(dto.getBasicSalary() + dto.getBonus());
        }

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToDTO(updatedEmployee);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    // Common DTO Conversion Method
    private EmployeeResponseDTO convertToDTO(Employee employee) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setDepartment(employee.getDepartment());
        dto.setEmail(employee.getEmail());
        dto.setPhone(employee.getPhone());

        if (employee.getCompany() != null) {
            CompanyDTO companyDTO = new CompanyDTO();
            companyDTO.setId(employee.getCompany().getId());
            companyDTO.setCompanyName(employee.getCompany().getCompanyName());
            companyDTO.setLocation(employee.getCompany().getLocation());

            dto.setCompany(companyDTO);
        }

        if (employee.getSalary() != null) {
            SalaryDTO salaryDTO = new SalaryDTO();
            salaryDTO.setId(employee.getSalary().getId());
            salaryDTO.setBasicSalary(employee.getSalary().getBasicSalary());
            salaryDTO.setBonus(employee.getSalary().getBonus());
            salaryDTO.setTotalSalary(employee.getSalary().getTotalSalary());

            dto.setSalary(salaryDTO);
        }

        return dto;
    }
=======
package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(employeeDetails.getName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());

        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
>>>>>>> 16dc1c6055b52b936cbf1f5eea155d7217ba0c0c
}