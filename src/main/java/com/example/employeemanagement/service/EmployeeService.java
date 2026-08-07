package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.CompanyResponseDTO;
import com.example.employeemanagement.dto.EmployeeRequestDTO;
import com.example.employeemanagement.dto.EmployeeResponseDTO;
import com.example.employeemanagement.dto.SalaryResponseDTO;
import com.example.employeemanagement.entity.Company;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Salary;
import com.example.employeemanagement.repository.CompanyRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CompanyRepository companyRepository;

    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO request) {

        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company Not Found"));

        Employee employee = new Employee();

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDesignation(request.getDesignation());
        employee.setDateOfJoining(request.getDateOfJoining());
        employee.setStatus(request.getStatus());
        employee.setCompany(company);

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToResponse(savedEmployee);
    }

    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        List<EmployeeResponseDTO> responseList = new ArrayList<>();

        for (Employee employee : employees) {
            responseList.add(mapToResponse(employee));
        }

        return responseList;
    }

    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        return mapToResponse(employee);
    }

    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company Not Found"));

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDesignation(request.getDesignation());
        employee.setDateOfJoining(request.getDateOfJoining());
        employee.setStatus(request.getStatus());
        employee.setCompany(company);

        Employee updatedEmployee = employeeRepository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    public String deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        employeeRepository.delete(employee);

        return "Employee Deleted Successfully";
    }

    private EmployeeResponseDTO mapToResponse(Employee employee) {

        EmployeeResponseDTO response = new EmployeeResponseDTO();

        response.setId(employee.getId());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setPhone(employee.getPhone());
        response.setDesignation(employee.getDesignation());
        response.setDateOfJoining(employee.getDateOfJoining());
        response.setStatus(employee.getStatus());

        if (employee.getCompany() != null) {

            CompanyResponseDTO companyDTO = new CompanyResponseDTO();

            companyDTO.setId(employee.getCompany().getId());
            companyDTO.setCompanyName(employee.getCompany().getCompanyName());
            companyDTO.setEmail(employee.getCompany().getEmail());
            companyDTO.setPhone(employee.getCompany().getPhone());
            companyDTO.setWebsite(employee.getCompany().getWebsite());
            companyDTO.setAddress(employee.getCompany().getAddress());
            companyDTO.setCity(employee.getCompany().getCity());
            companyDTO.setState(employee.getCompany().getState());
            companyDTO.setCountry(employee.getCompany().getCountry());

            response.setCompany(companyDTO);
        }

        if (employee.getSalary() != null) {

            Salary salary = employee.getSalary();

            SalaryResponseDTO salaryDTO = new SalaryResponseDTO();

            salaryDTO.setId(salary.getId());
            salaryDTO.setBasicSalary(salary.getBasicSalary());
            salaryDTO.setHra(salary.getHra());
            salaryDTO.setSpecialAllowance(salary.getSpecialAllowance());
            salaryDTO.setPerformanceBonus(salary.getPerformanceBonus());
            salaryDTO.setPf(salary.getPf());
            salaryDTO.setProfessionalTax(salary.getProfessionalTax());
            salaryDTO.setIncomeTax(salary.getIncomeTax());
            salaryDTO.setTotalSalary(salary.getTotalSalary());

            response.setSalary(salaryDTO);
        }

        return response;
    }
}