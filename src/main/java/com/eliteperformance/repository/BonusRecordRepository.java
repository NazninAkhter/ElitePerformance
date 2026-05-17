package com.eliteperformance.repository;

import com.eliteperformance.model.BonusRecord;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BonusRecordRepository {

    private final NamedParameterJdbcTemplate namedJdbc;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public BonusRecordRepository(NamedParameterJdbcTemplate namedJdbc, DataSource dataSource) {
        this.namedJdbc = namedJdbc;
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("bonus_records")
                .usingGeneratedKeyColumns("bonus_id");
    }

    private final RowMapper<BonusRecord> rowMapper = (rs, rowNum) -> {
        BonusRecord b = new BonusRecord();
        b.setBonusId(rs.getLong("bonus_id"));
        b.setEmployeeId(rs.getLong("employee_id"));
        b.setReviewYear(rs.getInt("review_year"));
        b.setTotalKpiScore(rs.getBigDecimal("total_kpi_score"));
        b.setCategory(rs.getString("category"));
        b.setBonusPercentage(rs.getBigDecimal("bonus_percentage"));
        b.setBonusAmount(rs.getBigDecimal("bonus_amount"));
        b.setTotalCompensation(rs.getBigDecimal("total_compensation"));
        b.setCreatedAt(rs.getTimestamp("created_at"));
        return b;
    };

    public BonusRecord save(BonusRecord record) {
        Map<String, Object> params = new HashMap<>();
        params.put("employee_id", record.getEmployeeId());
        params.put("review_year", record.getReviewYear());
        params.put("total_kpi_score", record.getTotalKpiScore());
        params.put("category", record.getCategory());
        params.put("bonus_percentage", record.getBonusPercentage());
        params.put("bonus_amount", record.getBonusAmount());
        params.put("total_compensation", record.getTotalCompensation());

        Number newId = simpleJdbcInsert.executeAndReturnKey(params);
        record.setBonusId(newId.longValue());
        return record;
    }

    public List<BonusRecord> findByEmployeeId(Long employeeId) {
        String sql = "SELECT * FROM bonus_records WHERE employee_id = :employeeId ORDER BY review_year DESC";
        MapSqlParameterSource params = new MapSqlParameterSource().addValue("employeeId", employeeId);
        return namedJdbc.query(sql, params, rowMapper);
    }

    public List<BonusRecord> findAll() {
        String sql = "SELECT * FROM bonus_records ORDER BY created_at DESC";
        return namedJdbc.query(sql, new MapSqlParameterSource(), rowMapper);
    }
}
