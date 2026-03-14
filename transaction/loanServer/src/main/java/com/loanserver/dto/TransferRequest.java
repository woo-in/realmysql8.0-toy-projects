package com.loanserver.dto;

import java.math.BigDecimal;

public class TransferRequest {
    private Long contractId;
    private String accountNumber;
    private BigDecimal amount;

    public TransferRequest() {} // JSON 파싱용 기본 생성자

    public TransferRequest(Long contractId, String accountNumber, BigDecimal amount) {
        this.contractId = contractId;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    // Getter, Setter 생략 가능 (프로젝트 스타일에 맞게 추가하세요)
    public Long getContractId() { return contractId; }
    public String getAccountNumber() { return accountNumber; }
    public BigDecimal getAmount() { return amount; }
}
