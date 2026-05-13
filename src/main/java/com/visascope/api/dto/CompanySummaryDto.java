package com.visascope.api.dto;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class CompanySummaryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String employerName;
    private List<Integer> yearsChecked;

    // Aggregated totals across ALL locations
    private Integer totalInitialApprovals;
    private Integer totalInitialDenials;
    private Integer totalContinuingApprovals;
    private Integer totalContinuingDenials;

    // Simple yes/no flags for the status card
    private Boolean filedNewH1B;
    private Boolean filedTransfer;

    // Breakdown by location
    private List<H1bPetitionDto> locationBreakdown;

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }

    public List<Integer> getYearsChecked() {
        return yearsChecked;
    }

    public void setYearsChecked(List<Integer> yearsChecked) {
        this.yearsChecked = yearsChecked;
    }

    public Integer getTotalInitialApprovals() {
        return totalInitialApprovals;
    }

    public void setTotalInitialApprovals(Integer totalInitialApprovals) {
        this.totalInitialApprovals = totalInitialApprovals;
    }

    public Integer getTotalInitialDenials() {
        return totalInitialDenials;
    }

    public void setTotalInitialDenials(Integer totalInitialDenials) {
        this.totalInitialDenials = totalInitialDenials;
    }

    public Integer getTotalContinuingApprovals() {
        return totalContinuingApprovals;
    }

    public void setTotalContinuingApprovals(Integer totalContinuingApprovals) {
        this.totalContinuingApprovals = totalContinuingApprovals;
    }

    public Integer getTotalContinuingDenials() {
        return totalContinuingDenials;
    }

    public void setTotalContinuingDenials(Integer totalContinuingDenials) {
        this.totalContinuingDenials = totalContinuingDenials;
    }

    public Boolean getFiledNewH1B() {
        return filedNewH1B;
    }

    public void setFiledNewH1B(Boolean filedNewH1B) {
        this.filedNewH1B = filedNewH1B;
    }

    public Boolean getFiledTransfer() {
        return filedTransfer;
    }

    public void setFiledTransfer(Boolean filedTransfer) {
        this.filedTransfer = filedTransfer;
    }

    public List<H1bPetitionDto> getLocationBreakdown() {
        return locationBreakdown;
    }

    public void setLocationBreakdown(List<H1bPetitionDto> locationBreakdown) {
        this.locationBreakdown = locationBreakdown;
    }
}
