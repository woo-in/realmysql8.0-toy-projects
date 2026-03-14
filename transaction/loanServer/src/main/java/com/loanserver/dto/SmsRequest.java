package com.loanserver.dto;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Data
public class SmsRequest {
    private Long contractId;
    private String phoneNumber;
    private String message;

    public SmsRequest(Long contractId, String phoneNumber, String message) {
        this.contractId = contractId;
        this.phoneNumber = phoneNumber;
        this.message = message;
    }
}
