package com.visascope.api.repository;

import com.visascope.api.model.H1bPetition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface H1bRepository extends JpaRepository<H1bPetition, String> {

    // Search by employer name (case-insensitive)
    List<H1bPetition> findByEmployerNameContainingIgnoreCase(String name);

    // Find by employer + specific fiscal years
    List<H1bPetition> findByEmployerNameContainingIgnoreCaseAndFiscalYearIn(String name, List<Integer> fiscalYears);

    Page<H1bPetition> findByFiscalYearAndStateIgnoreCase(Integer fiscalYear, String state, Pageable pageable);

    Page<H1bPetition> findByFiscalYear(Integer fiscalYear, Pageable pageable);

    Page<H1bPetition> findByStateIgnoreCase(String state, Pageable pageable);
}
