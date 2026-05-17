package com.eliteperformance.dto.response;

import java.math.BigDecimal;

public class BonusResponse {
    private Long bonusId;
    private Long employeeId;
    private String employeeName;
    private String designation;
    private Integer reviewYear;
    private BigDecimal baseSalary;

    private BigDecimal taskCompletion;
    private BigDecimal attendance;
    private BigDecimal teamCollaboration;
    private BigDecimal problemSolving;
    private BigDecimal communication;
    private BigDecimal leadership;
    private BigDecimal clientSatisfaction;


    private BigDecimal totalKpiScore;
    private String category;
    private BigDecimal bonusPercentage;
    private BigDecimal bonusAmount;
    private BigDecimal totalCompensation;

    public BonusResponse() {}

    public Long getBonusId() { return bonusId; }
    public void setBonusId(Long bonusId) { this.bonusId = bonusId; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Integer getReviewYear() { return reviewYear; }
    public void setReviewYear(Integer reviewYear) { this.reviewYear = reviewYear; }

    public BigDecimal getBaseSalary() { return baseSalary; }
    public void setBaseSalary(BigDecimal baseSalary) { this.baseSalary = baseSalary; }

    public BigDecimal getTaskCompletion() { return taskCompletion; }
    public void setTaskCompletion(BigDecimal taskCompletion) { this.taskCompletion = taskCompletion; }

    public BigDecimal getAttendance() { return attendance; }
    public void setAttendance(BigDecimal attendance) { this.attendance = attendance; }

    public BigDecimal getTeamCollaboration() { return teamCollaboration; }
    public void setTeamCollaboration(BigDecimal teamCollaboration) { this.teamCollaboration = teamCollaboration; }

    public BigDecimal getProblemSolving() { return problemSolving; }
    public void setProblemSolving(BigDecimal problemSolving) { this.problemSolving = problemSolving; }

    public BigDecimal getCommunication() { return communication; }
    public void setCommunication(BigDecimal communication) { this.communication = communication; }

    public BigDecimal getLeadership() { return leadership; }
    public void setLeadership(BigDecimal leadership) { this.leadership = leadership; }

    public BigDecimal getClientSatisfaction() { return clientSatisfaction; }
    public void setClientSatisfaction(BigDecimal clientSatisfaction) { this.clientSatisfaction = clientSatisfaction; }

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
}
