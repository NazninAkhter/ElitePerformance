package com.eliteperformance.controller;

import com.eliteperformance.dto.request.KpiRequest;
import com.eliteperformance.dto.response.ApiResponse;
import com.eliteperformance.dto.response.BonusResponse;
import com.eliteperformance.model.BonusRecord;
import com.eliteperformance.service.PerformanceService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/performances")
public class PerformanceController {

    private final PerformanceService performanceService;

    @Autowired
    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    @PostMapping("/calculate")
    @PreAuthorize("hasRole('MANAGER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BonusResponse>> calculateBonus(
            @Valid @RequestBody KpiRequest req,
            HttpServletRequest httpRequest) {

        Long reviewerId = (Long) httpRequest.getAttribute("employeeId");
        ApiResponse<BonusResponse> response = performanceService.calculateAndSave(req, reviewerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/my-bonuses")
    @PreAuthorize("hasRole('EMPLOYEE') or hasRole('MANAGER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<BonusRecord>>> getMyBonuses(HttpServletRequest httpRequest) {
        Long employeeId = (Long) httpRequest.getAttribute("employeeId");
        return ResponseEntity.ok(performanceService.getMyBonusRecords(employeeId));
    }

    @GetMapping("/all-bonuses")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<BonusRecord>>> getAllBonuses() {
        return ResponseEntity.ok(performanceService.getAllBonusRecords());
    }
}
