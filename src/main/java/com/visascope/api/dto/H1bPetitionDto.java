package com.visascope.api.dto;

import java.io.Serial;
import java.io.Serializable;

public class H1bPetitionDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Integer fiscalYear;
    private String employerName;
    private Integer initialApprovals;
    private Integer initialDenials;
    private Integer continuingApprovals;
    private Integer continuingDenials;
    private String classification;
    private String state;
    private String city;
    private String zipCode;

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

    public String getClassification() {
        return classification;
    }

    public void setClassification(String classification) {
        this.classification = classification;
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
}
