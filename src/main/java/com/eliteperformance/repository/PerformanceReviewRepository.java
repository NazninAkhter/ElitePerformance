package com.eliteperformance.repository;

import com.eliteperformance.model.PerformanceReview;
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
public class PerformanceReviewRepository {

    private final NamedParameterJdbcTemplate namedJdbc;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public PerformanceReviewRepository(NamedParameterJdbcTemplate namedJdbc, DataSource dataSource) {
        this.namedJdbc = namedJdbc;
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("performance_reviews")
                .usingGeneratedKeyColumns("review_id");
    }

    private final RowMapper<PerformanceReview> rowMapper = (rs, rowNum) -> {
        PerformanceReview pr = new PerformanceReview();
        pr.setReviewId(rs.getLong("review_id"));
        pr.setEmployeeId(rs.getLong("employee_id"));
        pr.setReviewYear(rs.getInt("review_year"));
        pr.setTaskCompletion(rs.getBigDecimal("task_completion"));
        pr.setAttendance(rs.getBigDecimal("attendance"));
        pr.setTeamCollaboration(rs.getBigDecimal("team_collaboration"));
        pr.setProblemSolving(rs.getBigDecimal("problem_solving"));
        pr.setCommunication(rs.getBigDecimal("communication"));
        pr.setLeadership(rs.getBigDecimal("leadership"));
        pr.setClientSatisfaction(rs.getBigDecimal("client_satisfaction"));
        pr.setTotalKpiScore(rs.getBigDecimal("total_kpi_score"));
        pr.setReviewedBy(rs.getObject("reviewed_by") != null ? rs.getLong("reviewed_by") : null);
        pr.setCreatedAt(rs.getTimestamp("created_at"));
        return pr;
    };

    public boolean existsByEmployeeIdAndYear(Long employeeId, Integer reviewYear) {
        String sql = "SELECT COUNT(*) FROM performance_reviews WHERE employee_id = :employeeId AND review_year = :reviewYear";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", employeeId)
                .addValue("reviewYear", reviewYear);
        Integer count = namedJdbc.queryForObject(sql, params, Integer.class);
        return count != null && count > 0;
    }

    public PerformanceReview save(PerformanceReview review) {
        Map<String, Object> params = new HashMap<>();
        params.put("employee_id", review.getEmployeeId());
        params.put("review_year", review.getReviewYear());
        params.put("task_completion", review.getTaskCompletion());
        params.put("attendance", review.getAttendance());
        params.put("team_collaboration", review.getTeamCollaboration());
        params.put("problem_solving", review.getProblemSolving());
        params.put("communication", review.getCommunication());
        params.put("leadership", review.getLeadership());
        params.put("client_satisfaction", review.getClientSatisfaction());
        params.put("total_kpi_score", review.getTotalKpiScore());
        params.put("reviewed_by", review.getReviewedBy());

        Number newId = simpleJdbcInsert.executeAndReturnKey(params);
        review.setReviewId(newId.longValue());
        return review;
    }

    public List<PerformanceReview> findByEmployeeId(Long employeeId) {
        String sql = "SELECT * FROM performance_reviews WHERE employee_id = :employeeId ORDER BY review_year DESC";
        MapSqlParameterSource params = new MapSqlParameterSource().addValue("employeeId", employeeId);
        return namedJdbc.query(sql, params, rowMapper);
    }

    public Optional<PerformanceReview> findById(Long reviewId) {
        String sql = "SELECT * FROM performance_reviews WHERE review_id = :reviewId";
        MapSqlParameterSource params = new MapSqlParameterSource().addValue("reviewId", reviewId);
        List<PerformanceReview> result = namedJdbc.query(sql, params, rowMapper);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }
}
