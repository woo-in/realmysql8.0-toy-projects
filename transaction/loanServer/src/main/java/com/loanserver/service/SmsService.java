package com.loanserver.service;

import com.loanserver.dto.SmsRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SmsService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String SMS_SERVER_URL = "http://localhost:8082/sms/send";

    public String sendSms(Long contractId, String phoneNumber, String message) {
        SmsRequest request = new SmsRequest(contractId, phoneNumber, message);
        try {
            System.out.println("[External] SMS 발송 요청 중...");
            return restTemplate.postForObject(SMS_SERVER_URL, request, String.class);
        } catch (Exception e) {
            System.err.println("[External] SMS 서버 통신 실패: " + e.getMessage());
            return "SMS_FAIL";
        }
    }

}
