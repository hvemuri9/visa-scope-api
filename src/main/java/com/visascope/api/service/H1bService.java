package com.visascope.api.service;

import com.visascope.api.dto.CompanySummaryDto;
import com.visascope.api.dto.H1bPetitionDto;
import com.visascope.api.model.H1bPetition;
import com.visascope.api.repository.H1bRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class H1bService implements IH1bService {

    @Autowired
    private H1bRepository h1bRepository;

    @Override
    public List<H1bPetitionDto> searchByCompany(String company) {
        if (company == null || company.isEmpty()) {
            return List.of();
        }
        return h1bRepository.findByEmployerNameContainingIgnoreCase(company)
                .stream()
                .map(H1bPetition::toDto)
                .toList();
    }

    @Override
    public CompanySummaryDto checkLastTwoYears(String company) {
        if (company == null || company.isBlank()) {
            return new CompanySummaryDto();
        }

        List<Integer> lastTwoYears = getLastTwoFiscalYears();
        String searchTerm = company.trim().toUpperCase();

        List<H1bPetition> records = h1bRepository.findByEmployerNameContainingIgnoreCaseAndFiscalYearIn(searchTerm, lastTwoYears);

        return buildSummary(company, records, lastTwoYears);
    }

    @Override
    public Page<H1bPetitionDto> getAllData(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "fiscalYear"));

        return h1bRepository.findAll(pageable).map(H1bPetition::toDto);
    }

    @Override
    public Page<H1bPetitionDto> filterByYearAndState(Integer year, String state, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "fiscalYear"));

        Page<H1bPetition> entityPage = null;

        boolean hasYear = year != null;
        boolean hasState = state != null && !state.isBlank();

        if (hasYear && hasState) {
            entityPage = h1bRepository.findByFiscalYearAndStateIgnoreCase(year, state, pageable);
        } else if (hasYear) {
            h1bRepository.findByFiscalYear(year, pageable);
        } else if (hasState) {
            h1bRepository.findByStateIgnoreCase(state, pageable);
        } else {
            entityPage = h1bRepository.findAll(pageable);
        }

        assert entityPage != null;
        return entityPage.map(H1bPetition::toDto);
    }

    @Override
    public CompanySummaryDto getCompanySummary(String company, Integer year) {
        if (company == null || company.isBlank()) {
            return new CompanySummaryDto();
        }

        List<H1bPetition> records;
        if (year != null) {
            records = h1bRepository.findByEmployerNameContainingIgnoreCaseAndFiscalYearIn(company, List.of(year));
        } else {
            records = h1bRepository.findByEmployerNameContainingIgnoreCase(company);
        }

        return buildSummary(company, records, year != null ? List.of(year) : null);
    }

    private List<Integer> getLastTwoFiscalYears() {
        LocalDate today = LocalDate.now();
        int currentFiscalYear;

        // If month is October (10), November (11), or December (12)
        // we have entered the next fiscal year
        if (today.getMonthValue() >= 10) {
            currentFiscalYear = today.getYear() + 1;
        } else {
            currentFiscalYear = today.getYear();
        }

        return List.of(currentFiscalYear, currentFiscalYear - 1);
    }

    private CompanySummaryDto buildSummary(String company, List<H1bPetition> records, List<Integer> yearsChecked) {

        CompanySummaryDto summary = new CompanySummaryDto();
        summary.setEmployerName(company);
        summary.setYearsChecked(yearsChecked);

        if (records == null || records.isEmpty()) {
            // No records found — set everything to 0 / false
            summary.setTotalInitialApprovals(0);
            summary.setTotalInitialDenials(0);
            summary.setTotalContinuingApprovals(0);
            summary.setTotalContinuingDenials(0);
            summary.setFiledNewH1B(false);
            summary.setFiledTransfer(false);
            summary.setLocationBreakdown(List.of());
            return summary;
        }

        // SUM across all location rows
        int totalInitialApprovals = records.stream()
                .mapToInt(p -> p.getInitialApprovals() != null
                        ? p.getInitialApprovals() : 0)
                .sum();

        int totalInitialDenials = records.stream()
                .mapToInt(p -> p.getInitialDenials() != null
                        ? p.getInitialDenials() : 0)
                .sum();

        int totalContinuingApprovals = records.stream()
                .mapToInt(p -> p.getContinuingApprovals() != null
                        ? p.getContinuingApprovals() : 0)
                .sum();

        int totalContinuingDenials = records.stream()
                .mapToInt(p -> p.getContinuingDenials() != null
                        ? p.getContinuingDenials() : 0)
                .sum();

        summary.setTotalInitialApprovals(totalInitialApprovals);
        summary.setTotalInitialDenials(totalInitialDenials);
        summary.setTotalContinuingApprovals(totalContinuingApprovals);
        summary.setTotalContinuingDenials(totalContinuingDenials);

        // Filed new H1B = company attempted at least one new petition
        summary.setFiledNewH1B((totalInitialApprovals + totalInitialDenials) > 0);

        // Filed transfer = company attempted at least one transfer/extension
        summary.setFiledTransfer((totalContinuingApprovals + totalContinuingDenials) > 0);

        // Location breakdown — individual rows converted to DTOs
        List<H1bPetitionDto> breakdown = records.stream()
                .map(H1bPetition::toDto)
                .collect(Collectors.toList());

        summary.setLocationBreakdown(breakdown);

        return summary;
    }
}
