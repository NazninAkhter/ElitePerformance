package com.eliteperformance.controller;

import com.eliteperformance.dto.request.LoginRequest;
import com.eliteperformance.dto.response.ApiResponse;
import com.eliteperformance.model.Employee;
import com.eliteperformance.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthController(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, Object>>> login(@Valid @RequestBody LoginRequest req) {
        Long empId;
        try {
            empId = Long.parseLong(req.getEmployeeId());
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid employee ID format"));
        }

        Employee employee = employeeRepository.findById(empId)
                .filter(e -> passwordEncoder.matches(req.getPassword(), e.getPassword()))
                .orElseThrow(() -> new RuntimeException("Invalid employee ID or password"));

        Map<String, Object> data = new HashMap<>();
        data.put("employeeId", employee.getEmployeeId());
        data.put("name", employee.getName());
        data.put("designation", employee.getDesignation());
        data.put("role", employee.getRole());
        data.put("message", "Login successful. Use X-Employee-Id: " + employee.getEmployeeId() +
                            " header for authenticated requests.");

        return ResponseEntity.ok(ApiResponse.success(data, "Login successful"));
    }
}
