package com.visascope.api.controller;

import com.visascope.api.dto.CompanySummaryDto;
import com.visascope.api.dto.H1bPetitionDto;
import com.visascope.api.service.IH1bService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visa/h1b")
@CrossOrigin(origins = "*")
public class H1bController {

    @Autowired
    private IH1bService h1bService;


    @GetMapping("/search")
    public ResponseEntity<List<H1bPetitionDto>> search(@RequestParam String company) {
        return ResponseEntity.ok(h1bService.searchByCompany(company));
    }

    @GetMapping("/check-recent")
    public ResponseEntity<CompanySummaryDto> checkRecent(@RequestParam String company) {
        return ResponseEntity.ok(h1bService.checkLastTwoYears(company));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<H1bPetitionDto>> getAll(@RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(h1bService.getAllData(page, size));
    }

    @GetMapping("/filter")
    public ResponseEntity<Page<H1bPetitionDto>> filter(@RequestParam(required = false) Integer year,
                                                       @RequestParam(required = false) String state,
                                                       @RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(h1bService.filterByYearAndState(year, state, page, size));
    }

    @GetMapping("/summary/{company}")
    public ResponseEntity<CompanySummaryDto> getSummary(@PathVariable String company,
                                                        @RequestParam(required = false) Integer year) {
        return ResponseEntity.ok(h1bService.getCompanySummary(company, year));
    }

}
