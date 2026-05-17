package com.eliteperformance.dto.request;

import jakarta.validation.constraints.*;

public class KpiRequest {

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    @NotNull(message = "Review year is required")
    @Min(value = 2000, message = "Review year must be valid")
    @Max(value = 2100, message = "Review year must be valid")
    private Integer reviewYear;

    @NotNull(message = "Task completion score is required")
    @DecimalMin(value = "0.0", message = "Task completion score cannot be negative")
    @DecimalMax(value = "25.0", message = "Task completion score cannot exceed 25")
    private Double taskCompletion;

    @NotNull(message = "Attendance score is required")
    @DecimalMin(value = "0.0", message = "Attendance score cannot be negative")
    @DecimalMax(value = "15.0", message = "Attendance score cannot exceed 15")
    private Double attendance;

    @NotNull(message = "Team collaboration score is required")
    @DecimalMin(value = "0.0", message = "Team collaboration score cannot be negative")
    @DecimalMax(value = "15.0", message = "Team collaboration score cannot exceed 15")
    private Double teamCollaboration;

    @NotNull(message = "Problem solving score is required")
    @DecimalMin(value = "0.0", message = "Problem solving score cannot be negative")
    @DecimalMax(value = "15.0", message = "Problem solving score cannot exceed 15")
    private Double problemSolving;

    @NotNull(message = "Communication score is required")
    @DecimalMin(value = "0.0", message = "Communication score cannot be negative")
    @DecimalMax(value = "10.0", message = "Communication score cannot exceed 10")
    private Double communication;

    @NotNull(message = "Leadership score is required")
    @DecimalMin(value = "0.0", message = "Leadership score cannot be negative")
    @DecimalMax(value = "10.0", message = "Leadership score cannot exceed 10")
    private Double leadership;

    @NotNull(message = "Client satisfaction score is required")
    @DecimalMin(value = "0.0", message = "Client satisfaction score cannot be negative")
    @DecimalMax(value = "10.0", message = "Client satisfaction score cannot exceed 10")
    private Double clientSatisfaction;

    public KpiRequest() {}

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public Integer getReviewYear() { return reviewYear; }
    public void setReviewYear(Integer reviewYear) { this.reviewYear = reviewYear; }

    public Double getTaskCompletion() { return taskCompletion; }
    public void setTaskCompletion(Double taskCompletion) { this.taskCompletion = taskCompletion; }

    public Double getAttendance() { return attendance; }
    public void setAttendance(Double attendance) { this.attendance = attendance; }

    public Double getTeamCollaboration() { return teamCollaboration; }
    public void setTeamCollaboration(Double teamCollaboration) { this.teamCollaboration = teamCollaboration; }

    public Double getProblemSolving() { return problemSolving; }
    public void setProblemSolving(Double problemSolving) { this.problemSolving = problemSolving; }

    public Double getCommunication() { return communication; }
    public void setCommunication(Double communication) { this.communication = communication; }

    public Double getLeadership() { return leadership; }
    public void setLeadership(Double leadership) { this.leadership = leadership; }

    public Double getClientSatisfaction() { return clientSatisfaction; }
    public void setClientSatisfaction(Double clientSatisfaction) { this.clientSatisfaction = clientSatisfaction; }
}
