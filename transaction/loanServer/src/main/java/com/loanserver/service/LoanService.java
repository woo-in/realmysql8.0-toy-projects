package com.loanserver.service;

import com.loanserver.dto.LoanSmsInfo;
import com.loanserver.dto.RepaymentSchedule;
import com.loanserver.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    /**
     * [내부 공정] 대출 계약, 계좌, 스케줄을 하나의 트랜잭션으로 저장
     * @return 생성된 대출 계약 ID
     */
    @Transactional
    public Long executeLoan(String customerName, BigDecimal amount, int months) {
        // 1. 대출 계약 저장
        Long contractId = saveContract(customerName, amount);

        // 2. 대출 계좌 생성
        saveAccount(contractId, amount);

        // 3. 상환 스케줄 생성 및 저장
        saveSchedules(contractId, amount, months);

        System.out.println("=== 내부 DB 저장 완료 (ID: " + contractId + ") ===");

        return contractId; // 상위 서비스로 ID 반환
    }

    public LoanSmsInfo getSmsInfo(Long contractId) {
        System.out.println("[Step 3] 계약 정보 조회 중... (ID: " + contractId + ")");
        return loanRepository.findSmsInfoById(contractId);
    }

    /**
     * 1. 대출 계약 저장
     */
    private Long saveContract(String customerName, BigDecimal amount) {
        BigDecimal interestRate = new BigDecimal("5.5"); // 고정 이율 가정
        Long contractId = loanRepository.saveContract(customerName, amount, interestRate, "APPROVED");
        System.out.println("[Step 1] 계약 저장 완료 - ID: " + contractId);
        return contractId;
    }

    /**
     * 2. 대출 계좌 생성
     */
    private void saveAccount(Long contractId, BigDecimal amount) {
        String accountNumber = "110-" + contractId + "-0001"; // 계좌번호 규칙
        loanRepository.saveAccount(contractId, accountNumber, amount);
        System.out.println("[Step 2] 계좌 생성 완료 - No: " + accountNumber);
    }

    /**
     * 3. 상환 스케줄 생성 및 저장
     */
    private void saveSchedules(Long contractId, BigDecimal amount, int months) {
        List<RepaymentSchedule> schedules = createSchedules(contractId, amount, months);
        loanRepository.saveRepaymentSchedules(schedules);
        System.out.println("[Step 3] 상환 스케줄 " + months + "건 저장 완료");
    }

    @Transactional
    public void saveSmsHistory(Long contractId, String phoneNumber, String message, String status) {
        System.out.println("[Step 5] SMS 발송 이력 저장 중... (ID: " + contractId + ", 결과: " + status + ")");
        loanRepository.saveSmsHistory(contractId, phoneNumber, message, status);
    }

    /**
     * 내부 헬퍼 메서드: 상환 스케줄 리스트 생성
     */
    private List<RepaymentSchedule> createSchedules(Long contractId, BigDecimal totalAmount, int months) {
        List<RepaymentSchedule> schedules = new ArrayList<>();
        BigDecimal monthlyPrincipal = totalAmount.divide(new BigDecimal(months), 2, RoundingMode.HALF_UP);

        for (int i = 1; i <= months; i++) {
            RepaymentSchedule schedule = new RepaymentSchedule(
                    contractId,
                    i,
                    LocalDate.now().plusMonths(i),
                    monthlyPrincipal,
                    BigDecimal.ZERO
            );
            schedules.add(schedule);
        }
        return schedules;
    }
}