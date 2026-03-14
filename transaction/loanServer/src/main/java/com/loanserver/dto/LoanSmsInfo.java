package com.loanserver.dto;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@Data
public class LoanSmsInfo {

    private Long contractId;
    private String customerName;
    private BigDecimal loanAmount;
    private String status;
    private String phoneNumber; // 실제 환경에선 고객 테이블에서 가져오겠지만, 여기선 시뮬레이션용으로 포함합니다.

    public LoanSmsInfo(Long contractId, String customerName, BigDecimal loanAmount, String status) {
        this.contractId = contractId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.status = status;
        this.phoneNumber = "010-1234-5678"; // 테스트용 고정값
    }

}
