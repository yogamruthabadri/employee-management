package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.CompanyRequestDTO;
import com.example.employeemanagement.dto.CompanyResponseDTO;
import com.example.employeemanagement.entity.Company;
import com.example.employeemanagement.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public CompanyResponseDTO createCompany(CompanyRequestDTO request) {

        Company company = new Company();

        company.setCompanyName(request.getCompanyName());
        company.setEmail(request.getEmail());
        company.setPhone(request.getPhone());
        company.setWebsite(request.getWebsite());
        company.setAddress(request.getAddress());
        company.setCity(request.getCity());
        company.setState(request.getState());
        company.setCountry(request.getCountry());

        Company savedCompany = companyRepository.save(company);

        return convertToDTO(savedCompany);
    }

    public List<CompanyResponseDTO> getAllCompanies() {

        return companyRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CompanyResponseDTO getCompanyById(Long id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Company not found with id : " + id)
                );

        return convertToDTO(company);
    }

    public CompanyResponseDTO updateCompany(Long id, CompanyRequestDTO request) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Company not found with id : " + id)
                );

        company.setCompanyName(request.getCompanyName());
        company.setEmail(request.getEmail());
        company.setPhone(request.getPhone());
        company.setWebsite(request.getWebsite());
        company.setAddress(request.getAddress());
        company.setCity(request.getCity());
        company.setState(request.getState());
        company.setCountry(request.getCountry());

        Company updatedCompany = companyRepository.save(company);

        return convertToDTO(updatedCompany);
    }

    public String deleteCompany(Long id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Company not found with id : " + id)
                );

        companyRepository.delete(company);

        return "Company deleted successfully";
    }

    private CompanyResponseDTO convertToDTO(Company company) {

        CompanyResponseDTO response = new CompanyResponseDTO();

        response.setId(company.getId());
        response.setCompanyName(company.getCompanyName());
        response.setEmail(company.getEmail());
        response.setPhone(company.getPhone());
        response.setWebsite(company.getWebsite());
        response.setAddress(company.getAddress());
        response.setCity(company.getCity());
        response.setState(company.getState());
        response.setCountry(company.getCountry());

        return response;
    }
}