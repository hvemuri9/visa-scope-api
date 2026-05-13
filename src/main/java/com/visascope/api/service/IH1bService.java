package com.visascope.api.service;

import com.visascope.api.dto.CompanySummaryDto;
import com.visascope.api.dto.H1bPetitionDto;
import com.visascope.api.model.H1bPetition;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Service layer for H1B Petition business logic.
 *
 * Responsibilities:
 *   - Search petitions by company name
 *   - Check if company filed new H1B or transfer in last 2 fiscal years
 *   - Get paginated full dataset
 *   - Filter by year and/or state
 *   - Get aggregated company summary
 *   - Convert Entity → DTO (strips taxIdLast4, enriches NAICS description)
 */
public interface IH1bService {

    /**
     * Case-insensitive partial match on employerNameUpper
     * Example: "amazon" matches "AMAZON WEB SERVICES", "AMAZON.COM INC"
     *
     * @param company search company name
     * @return Returns all rows across all years and all locations
     */
    List<H1bPetitionDto> searchByCompany(String company);

    /**
     * Calculates last 2 fiscal years dynamically (not hardcoded)
     *
     * @param company search company name
     * @return company summary dto
     */
    CompanySummaryDto checkLastTwoYears(String company);

    /**
     * Get all records paginated
     *
     * @param page page number
     * @param size number of records
     * @return Returns all records sorted by fiscal year descending
     */
    Page<H1bPetitionDto> getAllData(int page, int size);

    /**
     * Filter by year and/or state
     *
     * @param year fiscal year oct - sep
     * @param state state
     * @param page page number
     * @param size number of records
     * @return
     */
    Page<H1bPetitionDto> filterByYearAndState(Integer year, String state, int page, int size);

    /**
     * Get company summary by year
     *
     * @param company search company name
     * @param year search year
     * @return company summary
     */
    CompanySummaryDto getCompanySummary(String company, Integer year);
}
