package com.loanserver.repository;

import com.loanserver.dto.LoanSmsInfo;
import com.loanserver.dto.RepaymentSchedule;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

@Repository
public class LoanRepository {

    private final JdbcTemplate jdbcTemplate;

    public LoanRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 1. 대출 계약 저장 (GeneratedKeyHolder를 사용해 생성된 PK를 가져옴)
     */
    public Long saveContract(String customerName, BigDecimal amount, BigDecimal rate, String status) {
        String sql = "INSERT INTO loan_contract (customer_name, loan_amount, interest_rate, contract_status) VALUES (?, ?, ?, ?)";
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, customerName);
            ps.setBigDecimal(2, amount);
            ps.setBigDecimal(3, rate);
            ps.setString(4, status);
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    /**
     * 2. 대출 계좌 생성
     */
    public void saveAccount(Long contractId, String accountNumber, BigDecimal initialBalance) {
        String sql = "INSERT INTO loan_account (contract_id, account_number, balance) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, contractId, accountNumber, initialBalance);
    }

    /**
     * 3. 상환 스케줄 저장 (Batch Insert로 성능 최적화)
     */
    public void saveRepaymentSchedules(List<RepaymentSchedule> schedules) {
        String sql = "INSERT INTO repayment_schedule (contract_id, round_no, due_date, principal_amount, interest_amount) VALUES (?, ?, ?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                RepaymentSchedule schedule = schedules.get(i);
                ps.setLong(1, schedule.getContractId());
                ps.setInt(2, schedule.getRoundNo());
                ps.setDate(3, java.sql.Date.valueOf(schedule.getDueDate()));
                ps.setBigDecimal(4, schedule.getPrincipalAmount());
                ps.setBigDecimal(5, schedule.getInterestAmount());
            }

            @Override
            public int getBatchSize() {
                return schedules.size();
            }
        });
    }

    public LoanSmsInfo findSmsInfoById(Long contractId) {
        String sql = "SELECT id, customer_name, loan_amount, contract_status FROM loan_contract WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                new LoanSmsInfo(
                        rs.getLong("id"),
                        rs.getString("customer_name"),
                        rs.getBigDecimal("loan_amount"),
                        rs.getString("contract_status")
                ), contractId);
    }

    /**
     * 4. SMS 이력 저장
     */
    public void saveSmsHistory(Long contractId, String phoneNumber, String content, String status) {
        String sql = "INSERT INTO sms_history (contract_id, phone_number, message_content, status) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, contractId, phoneNumber, content, status);
    }
}
