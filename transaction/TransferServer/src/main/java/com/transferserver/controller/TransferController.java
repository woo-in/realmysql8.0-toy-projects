package com.transferserver.controller;

import com.transferserver.dto.TransferRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {
    @PostMapping("/transfer/deposit")
    public ResponseEntity<String> deposit(@RequestBody TransferRequest request) {
        // 나중에 여기에 Thread.sleep()을 넣어서 지연을 시뮬레이션할 예정!
        System.out.println("입금 요청 수신: " + request.getAmount() + "원");
        return ResponseEntity.ok("SUCCESS");
    }
}
