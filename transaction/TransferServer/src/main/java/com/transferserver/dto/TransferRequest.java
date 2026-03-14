package com.transferserver.dto;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@Data
public class TransferRequest {

    private Long contractId;       // 대출 계약 ID (추적용)
    private String accountNumber;  // 입금할 계좌 번호
    private BigDecimal amount;     // 입금 금액

    // 기본 생성자 (JSON 파싱을 위해 필수)
    public TransferRequest() {}

    public TransferRequest(Long contractId, String accountNumber, BigDecimal amount) {
        this.contractId = contractId;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

}
