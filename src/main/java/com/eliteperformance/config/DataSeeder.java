package com.eliteperformance.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final NamedParameterJdbcTemplate namedJdbc;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DataSeeder(NamedParameterJdbcTemplate namedJdbc, PasswordEncoder passwordEncoder) {
        this.namedJdbc = namedJdbc;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        Integer count = namedJdbc.queryForObject(
                "SELECT COUNT(*) FROM employees",
                new MapSqlParameterSource(),
                Integer.class
        );

        if (count != null && count > 0) {
            System.out.println("[DataSeeder] Employees already exist, skipping seed.");
            return;
        }

        System.out.println("[DataSeeder] Seeding default employees...");

        insertEmployee("Admin User",    "System Administrator", 100000.00, "ADMIN",    "admin123",    "2023-01-01");
        insertEmployee("Rahim Manager", "Department Manager",    75000.00, "MANAGER",  "manager123",  "2022-06-01");
        insertEmployee("Karim Employee","Software Engineer",      50000.00, "EMPLOYEE", "emp123",      "2021-03-15");

        System.out.println("[DataSeeder] Done! Seeded 3 employees.");
        System.out.println("[DataSeeder] Login credentials:");
        System.out.println("[DataSeeder]   ID 1 -> ADMIN    -> password: admin123");
        System.out.println("[DataSeeder]   ID 2 -> MANAGER  -> password: manager123");
        System.out.println("[DataSeeder]   ID 3 -> EMPLOYEE -> password: emp123");
    }

    private void insertEmployee(String name, String designation, double salary,
                                 String role, String rawPassword, String promotionDate) {
        String encodedPassword = passwordEncoder.encode(rawPassword);
        String sql = "INSERT INTO employees (name, designation, base_salary, role, password, last_promotion_date) " +
                     "VALUES (:name, :designation, :salary, :role, :password, :date)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", name)
                .addValue("designation", designation)
                .addValue("salary", salary)
                .addValue("role", role)
                .addValue("password", encodedPassword)
                .addValue("date", java.sql.Date.valueOf(promotionDate));
        namedJdbc.update(sql, params);
        System.out.println("[DataSeeder] Inserted " + role + ": " + name);
    }
}
