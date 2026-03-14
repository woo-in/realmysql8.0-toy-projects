package com.loanserver.service;

import com.loanserver.dto.LoanSmsInfo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class LoanExecutionService {

    private final LoanService loanService;
    private final TransferService transferService;
    private final SmsService smsService;

    public LoanExecutionService(LoanService loanService, TransferService transferService , SmsService smsService) {
        this.loanService = loanService;
        this.transferService = transferService;
        this.smsService = smsService;
    }

    @Transactional
    public void execute(String customerName, BigDecimal amount) {
        // 1. 내부 DB 저장 (계약, 계좌, 스케줄)
        Long contractId = loanService.executeLoan(customerName, amount, 12);

        // 2. 외부 이체 요청
        String targetAccountNumber = "110-" + contractId + "-0001";
        transferService.requestDeposit(contractId, targetAccountNumber, amount);

        // 3. 계약 정보 조회 (문자 발송용)
        LoanSmsInfo smsInfo = loanService.getSmsInfo(contractId);

        // 4. 외부 SMS 발송 요청
        String message = String.format("[%s님 대출 승인] 금액: %s원이 입금되었습니다.",
                smsInfo.getCustomerName(), smsInfo.getLoanAmount());
        String smsResult = smsService.sendSms(contractId, smsInfo.getPhoneNumber(), message);

        // 5. SMS 발송 이력 저장 (내부 DB)
        loanService.saveSmsHistory(contractId, smsInfo.getPhoneNumber(), message, smsResult);

        System.out.println("=== [전체 프로세스 완료] ===");
    }

}
