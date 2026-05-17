package com.eliteperformance.service;

import com.eliteperformance.dto.request.KpiRequest;
import com.eliteperformance.dto.response.ApiResponse;
import com.eliteperformance.dto.response.BonusResponse;
import com.eliteperformance.exception.DuplicateReviewException;
import com.eliteperformance.exception.ResourceNotFoundException;
import com.eliteperformance.model.BonusRecord;
import com.eliteperformance.model.Employee;
import com.eliteperformance.model.PerformanceReview;
import com.eliteperformance.repository.BonusRecordRepository;
import com.eliteperformance.repository.EmployeeRepository;
import com.eliteperformance.repository.PerformanceReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PerformanceService {

    private final EmployeeRepository employeeRepository;
    private final PerformanceReviewRepository reviewRepository;
    private final BonusRecordRepository bonusRecordRepository;

    @Autowired
    public PerformanceService(EmployeeRepository employeeRepository,
                               PerformanceReviewRepository reviewRepository,
                               BonusRecordRepository bonusRecordRepository) {
        this.employeeRepository = employeeRepository;
        this.reviewRepository = reviewRepository;
        this.bonusRecordRepository = bonusRecordRepository;
    }

    @Transactional
    public ApiResponse<BonusResponse> calculateAndSave(KpiRequest req, Long reviewerEmployeeId) {
        Employee employee = employeeRepository.findById(req.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + req.getEmployeeId()));

        if (reviewRepository.existsByEmployeeIdAndYear(req.getEmployeeId(), req.getReviewYear())) {
            throw new DuplicateReviewException(
                    "Performance review for employee " + req.getEmployeeId() +
                    " and year " + req.getReviewYear() + " already exists.");
        }

        // Step 3: Calculate total KPI score
        BigDecimal totalKpi = calculateTotalKpi(req);

        // Step 4: Determine employee category
        String category = determineCategory(totalKpi);

        // Step 5: Calculate bonus
        BigDecimal bonusPercentage = getBonusPercentage(category);
        BigDecimal bonusAmount = employee.getBaseSalary()
                .multiply(bonusPercentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal totalCompensation = employee.getBaseSalary().add(bonusAmount);

        // Step 8: Save performance review (if this fails, transaction rolls back)
        PerformanceReview review = new PerformanceReview();
        review.setEmployeeId(req.getEmployeeId());
        review.setReviewYear(req.getReviewYear());
        review.setTaskCompletion(BigDecimal.valueOf(req.getTaskCompletion()));
        review.setAttendance(BigDecimal.valueOf(req.getAttendance()));
        review.setTeamCollaboration(BigDecimal.valueOf(req.getTeamCollaboration()));
        review.setProblemSolving(BigDecimal.valueOf(req.getProblemSolving()));
        review.setCommunication(BigDecimal.valueOf(req.getCommunication()));
        review.setLeadership(BigDecimal.valueOf(req.getLeadership()));
        review.setClientSatisfaction(BigDecimal.valueOf(req.getClientSatisfaction()));
        review.setTotalKpiScore(totalKpi);
        review.setReviewedBy(reviewerEmployeeId);
        PerformanceReview savedReview = reviewRepository.save(review);

        // Step 8: Save bonus record (if this fails, everything rolls back)
        BonusRecord bonusRecord = new BonusRecord();
        bonusRecord.setEmployeeId(req.getEmployeeId());
        bonusRecord.setReviewYear(req.getReviewYear());
        bonusRecord.setTotalKpiScore(totalKpi);
        bonusRecord.setCategory(category);
        bonusRecord.setBonusPercentage(bonusPercentage);
        bonusRecord.setBonusAmount(bonusAmount);
        bonusRecord.setTotalCompensation(totalCompensation);
        BonusRecord savedBonus = bonusRecordRepository.save(bonusRecord);

        // Build full response
        BonusResponse response = buildResponse(employee, savedReview, savedBonus);
        return ApiResponse.success(response, "Performance review calculated and saved successfully");
    }

    public ApiResponse<List<BonusRecord>> getMyBonusRecords(Long employeeId) {
        // Verify employee exists
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + employeeId));
        List<BonusRecord> records = bonusRecordRepository.findByEmployeeId(employeeId);
        return ApiResponse.success(records, "Bonus records retrieved successfully");
    }

    public ApiResponse<List<BonusRecord>> getAllBonusRecords() {
        return ApiResponse.success(bonusRecordRepository.findAll(), "All bonus records retrieved");
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    private BigDecimal calculateTotalKpi(KpiRequest req) {
        double total = req.getTaskCompletion()
                + req.getAttendance()
                + req.getTeamCollaboration()
                + req.getProblemSolving()
                + req.getCommunication()
                + req.getLeadership()
                + req.getClientSatisfaction();
        return BigDecimal.valueOf(total).setScale(2, RoundingMode.HALF_UP);
    }

    private String determineCategory(BigDecimal kpiScore) {
        double score = kpiScore.doubleValue();
        if (score >= 90) return "Gold Tier";
        if (score >= 75) return "Silver Tier";
        if (score >= 60) return "Bronze Tier";
        return "No Tier";
    }

    private BigDecimal getBonusPercentage(String category) {
        return switch (category) {
            case "Gold Tier"   -> BigDecimal.valueOf(20);
            case "Silver Tier" -> BigDecimal.valueOf(12);
            case "Bronze Tier" -> BigDecimal.valueOf(5);
            default            -> BigDecimal.ZERO;
        };
    }

    private BonusResponse buildResponse(Employee emp, PerformanceReview review, BonusRecord bonus) {
        BonusResponse r = new BonusResponse();
        r.setBonusId(bonus.getBonusId());
        r.setEmployeeId(emp.getEmployeeId());
        r.setEmployeeName(emp.getName());
        r.setDesignation(emp.getDesignation());
        r.setReviewYear(review.getReviewYear());
        r.setBaseSalary(emp.getBaseSalary());
        r.setTaskCompletion(review.getTaskCompletion());
        r.setAttendance(review.getAttendance());
        r.setTeamCollaboration(review.getTeamCollaboration());
        r.setProblemSolving(review.getProblemSolving());
        r.setCommunication(review.getCommunication());
        r.setLeadership(review.getLeadership());
        r.setClientSatisfaction(review.getClientSatisfaction());
        r.setTotalKpiScore(bonus.getTotalKpiScore());
        r.setCategory(bonus.getCategory());
        r.setBonusPercentage(bonus.getBonusPercentage());
        r.setBonusAmount(bonus.getBonusAmount());
        r.setTotalCompensation(bonus.getTotalCompensation());
        return r;
    }
}
