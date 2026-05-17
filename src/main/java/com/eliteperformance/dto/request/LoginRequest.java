package com.eliteperformance.dto.request;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
//For admin: employee_Id:1 password:admin123
//For manager: employee_Id:2 password:manager123
//For employee: employee_Id:3 password:emp123

    @NotBlank(message = "Employee ID is required")
    private String employeeId;

    @NotBlank(message = "Password is required")
    private String password;

    public LoginRequest() {}

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
