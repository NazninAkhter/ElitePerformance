package com.eliteperformance.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class PerformanceReview {
    private Long reviewId;
    private Long employeeId;
    private Integer reviewYear;
    private BigDecimal taskCompletion;
    private BigDecimal attendance;
    private BigDecimal teamCollaboration;
    private BigDecimal problemSolving;
    private BigDecimal communication;
    private BigDecimal leadership;
    private BigDecimal clientSatisfaction;
    private BigDecimal totalKpiScore;
    private Long reviewedBy;
    private Timestamp createdAt;

    public PerformanceReview() {}

    public Long getReviewId() { return reviewId; }
    public void setReviewId(Long reviewId) { this.reviewId = reviewId; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public Integer getReviewYear() { return reviewYear; }
    public void setReviewYear(Integer reviewYear) { this.reviewYear = reviewYear; }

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

    public Long getReviewedBy() { return reviewedBy; }
    public void setReviewedBy(Long reviewedBy) { this.reviewedBy = reviewedBy; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
