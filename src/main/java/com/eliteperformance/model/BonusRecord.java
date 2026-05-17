package com.eliteperformance.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class BonusRecord {
    private Long bonusId;
    private Long employeeId;
    private Integer reviewYear;
    private BigDecimal totalKpiScore;
    private String category;
    private BigDecimal bonusPercentage;
    private BigDecimal bonusAmount;
    private BigDecimal totalCompensation;
    private Timestamp createdAt;

    public BonusRecord() {}

    public Long getBonusId() { return bonusId; }
    public void setBonusId(Long bonusId) { this.bonusId = bonusId; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public Integer getReviewYear() { return reviewYear; }
    public void setReviewYear(Integer reviewYear) { this.reviewYear = reviewYear; }

    public BigDecimal getTotalKpiScore() { return totalKpiScore; }
    public void setTotalKpiScore(BigDecimal totalKpiScore) { this.totalKpiScore = totalKpiScore; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getBonusPercentage() { return bonusPercentage; }
    public void setBonusPercentage(BigDecimal bonusPercentage) { this.bonusPercentage = bonusPercentage; }

    public BigDecimal getBonusAmount() { return bonusAmount; }
    public void setBonusAmount(BigDecimal bonusAmount) { this.bonusAmount = bonusAmount; }

    public BigDecimal getTotalCompensation() { return totalCompensation; }
    public void setTotalCompensation(BigDecimal totalCompensation) { this.totalCompensation = totalCompensation; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
