package com.smsserver.dto;

import lombok.Data;

@Data
public class SmsRequest {
    private Long contractId;
    private String phoneNumber;
    private String message;
}
