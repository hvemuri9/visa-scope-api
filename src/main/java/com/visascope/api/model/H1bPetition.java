package com.visascope.api.model;

import com.visascope.api.dto.H1bPetitionDto;
import com.visascope.api.enums.ClassificationCode;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "h1b_petition")
public class H1bPetition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Core fields
    private Integer fiscalYear;
    private String employerName;
    private String employerNameUpper;   // for fast search, stored uppercase

    // Petition counts
    private Integer initialApprovals;    // New H1B approved
    private Integer initialDenials;      // New H1B denied
    private Integer continuingApprovals; // Transfer/Extension approved
    private Integer continuingDenials;   // Transfer/Extension denied

    // Industry — stored as enum code e.g. "54"
    @Enumerated(EnumType.STRING)
    private ClassificationCode classificationCode;

    // Tax ID — stored but NEVER sent to frontend
    private String taxIdLast4;

    // Location
    private String state;
    private String city;
    private String zipCode;

    // Audit
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }

    public String getEmployerNameUpper() {
        return employerNameUpper;
    }

    public void setEmployerNameUpper(String employerNameUpper) {
        this.employerNameUpper = employerNameUpper;
    }

    public Integer getInitialApprovals() {
        return initialApprovals;
    }

    public void setInitialApprovals(Integer initialApprovals) {
        this.initialApprovals = initialApprovals;
    }

    public Integer getInitialDenials() {
        return initialDenials;
    }

    public void setInitialDenials(Integer initialDenials) {
        this.initialDenials = initialDenials;
    }

    public Integer getContinuingApprovals() {
        return continuingApprovals;
    }

    public void setContinuingApprovals(Integer continuingApprovals) {
        this.continuingApprovals = continuingApprovals;
    }

    public Integer getContinuingDenials() {
        return continuingDenials;
    }

    public void setContinuingDenials(Integer continuingDenials) {
        this.continuingDenials = continuingDenials;
    }

    public ClassificationCode getNaicsCode() {
        return classificationCode;
    }

    public void setNaicsCode(ClassificationCode classificationCode) {
        this.classificationCode = classificationCode;
    }

    public String getTaxIdLast4() {
        return taxIdLast4;
    }

    public void setTaxIdLast4(String taxIdLast4) {
        this.taxIdLast4 = taxIdLast4;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public static H1bPetitionDto toDto(H1bPetition entity) {
        H1bPetitionDto dto = new H1bPetitionDto();
        dto.setFiscalYear(entity.getFiscalYear());
        dto.setEmployerName(entity.getEmployerName());
        dto.setInitialApprovals(entity.getInitialApprovals());
        dto.setInitialDenials(entity.getInitialDenials());
        dto.setContinuingApprovals(entity.getContinuingApprovals());
        dto.setContinuingDenials(entity.getContinuingDenials());
        dto.setState(entity.getState());
        dto.setCity(entity.getCity());
        dto.setZipCode(entity.getZipCode());

        // Convert NAICS enum to description for frontend
        // Example: NaicsCode.PROFESSIONAL_SERVICES → "Professional, Scientific and Technical Services"
        if (entity.getNaicsCode() != null) {
            dto.setClassification(entity.getNaicsCode().getDescription());
        }
        return dto;
    }
}
