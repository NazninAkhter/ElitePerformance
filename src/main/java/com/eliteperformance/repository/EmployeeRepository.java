package com.eliteperformance.repository;

import com.eliteperformance.model.Employee;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class EmployeeRepository {

    private final NamedParameterJdbcTemplate namedJdbc;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public EmployeeRepository(NamedParameterJdbcTemplate namedJdbc, DataSource dataSource) {
        this.namedJdbc = namedJdbc;
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("employees")
                .usingGeneratedKeyColumns("employee_id");
    }

    private final RowMapper<Employee> rowMapper = (rs, rowNum) -> {
        Employee e = new Employee();
        e.setEmployeeId(rs.getLong("employee_id"));
        e.setName(rs.getString("name"));
        e.setDesignation(rs.getString("designation"));
        e.setBaseSalary(rs.getBigDecimal("base_salary"));
        e.setRole(rs.getString("role"));
        e.setPassword(rs.getString("password"));
        e.setLastPromotionDate(rs.getDate("last_promotion_date"));
        e.setCreatedAt(rs.getTimestamp("created_at"));
        e.setUpdatedAt(rs.getTimestamp("updated_at"));
        return e;
    };

    public Optional<Employee> findById(Long employeeId) {
        String sql = "SELECT * FROM employees WHERE employee_id = :employeeId";
        MapSqlParameterSource params = new MapSqlParameterSource().addValue("employeeId", employeeId);
        List<Employee> result = namedJdbc.query(sql, params, rowMapper);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    public List<Employee> findAll() {
        String sql = "SELECT * FROM employees ORDER BY employee_id DESC";
        return namedJdbc.query(sql, new MapSqlParameterSource(), rowMapper);
    }

    public Employee save(Employee employee) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", employee.getName());
        params.put("designation", employee.getDesignation());
        params.put("base_salary", employee.getBaseSalary());
        params.put("role", employee.getRole() != null ? employee.getRole() : "EMPLOYEE");
        params.put("password", employee.getPassword());
        params.put("last_promotion_date", employee.getLastPromotionDate());

        Number newId = simpleJdbcInsert.executeAndReturnKey(params);
        employee.setEmployeeId(newId.longValue());
        return employee;
    }
}
