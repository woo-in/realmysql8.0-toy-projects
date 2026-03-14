package com.loanserver.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RepaymentSchedule {
    private Long id;
    private Long contractId;
    private Integer roundNo;
    private LocalDate dueDate;
    private BigDecimal principalAmount;
    private BigDecimal interestAmount;
    private boolean isPaid;

    // 기본 생성자
    public RepaymentSchedule() {}

    // Repository에서 저장을 위해 사용할 생성자
    public RepaymentSchedule(Long contractId, Integer roundNo, LocalDate dueDate, BigDecimal principalAmount, BigDecimal interestAmount) {
        this.contractId = contractId;
        this.roundNo = roundNo;
        this.dueDate = dueDate;
        this.principalAmount = principalAmount;
        this.interestAmount = interestAmount;
        this.isPaid = false; // 기본값
    }

    // Getter & Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getContractId() { return contractId; }
    public void setContractId(Long contractId) { this.contractId = contractId; }

    public Integer getRoundNo() { return roundNo; }
    public void setRoundNo(Integer roundNo) { this.roundNo = roundNo; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(BigDecimal principalAmount) { this.principalAmount = principalAmount; }

    public BigDecimal getInterestAmount() { return interestAmount; }
    public void setInterestAmount(BigDecimal interestAmount) { this.interestAmount = interestAmount; }

    public boolean isPaid() { return isPaid; }
    public void setPaid(boolean paid) { isPaid = paid; }
}
