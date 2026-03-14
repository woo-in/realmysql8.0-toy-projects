package com.smsserver.controller;


import com.smsserver.dto.SmsRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SmsController {
    @PostMapping("/sms/send")
    public ResponseEntity<String> sendSms(@RequestBody SmsRequest request) {

        System.out.println("[SMS 서버] 수신 번호: " + request.getPhoneNumber());
        System.out.println("[SMS 서버] 메시지 내용: " + request.getMessage());

        // 여기서 지체 가능

        // 실제 발송 로직은 생략하고 성공 응답만 반환
        return ResponseEntity.ok("SMS_SUCCESS");
    }
}
