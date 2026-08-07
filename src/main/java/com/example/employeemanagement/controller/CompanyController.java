package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.CompanyRequestDTO;
import com.example.employeemanagement.dto.CompanyResponseDTO;
import com.example.employeemanagement.service.CompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }


    @PostMapping
    public ResponseEntity<CompanyResponseDTO> createCompany(
            @RequestBody CompanyRequestDTO companyRequestDTO) {

        return ResponseEntity.ok(
                companyService.createCompany(companyRequestDTO)
        );
    }


    @GetMapping
    public ResponseEntity<List<CompanyResponseDTO>> getAllCompanies() {

        return ResponseEntity.ok(
                companyService.getAllCompanies()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponseDTO> getCompanyById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                companyService.getCompanyById(id)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponseDTO> updateCompany(
            @PathVariable Long id,
            @RequestBody CompanyRequestDTO companyRequestDTO) {

        return ResponseEntity.ok(
                companyService.updateCompany(id, companyRequestDTO)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                companyService.deleteCompany(id)
        );
    }
}