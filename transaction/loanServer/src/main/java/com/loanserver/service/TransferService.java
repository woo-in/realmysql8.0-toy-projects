package com.loanserver.service;

import com.loanserver.dto.TransferRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
public class TransferService {

    private final RestTemplate restTemplate;
    private final String TRANSFER_SERVER_URL = "http://localhost:8081/transfer/deposit";

    public TransferService() {
        this.restTemplate = new RestTemplate(); // 실제로는 Bean 으로 등록해 사용하는 것이 좋습니다.
    }

    /**
     * 이체 서버에 입금 요청을 보냅니다.
     */
    public void requestDeposit(Long contractId, String accountNumber, BigDecimal amount) {
        TransferRequest request = new TransferRequest(contractId, accountNumber, amount);

        try {
            System.out.println("[External] 이체 서버로 입금 요청 중... (ID: " + contractId + ")");

            // POST 요청 발송
            String response = restTemplate.postForObject(TRANSFER_SERVER_URL, request, String.class);

            if (!"SUCCESS".equals(response)) {
                throw new RuntimeException("이체 서버 응답 실패: " + response);
            }

            System.out.println("[External] 이체 성공 응답 수신 완료");

        } catch (Exception e) {
            System.err.println("[External] 이체 중 에러 발생: " + e.getMessage());
            // 여기서 발생한 예외가 LoanService의 @Transactional에 의해 롤백을 유도하게 됩니다.
            throw new RuntimeException("이체 실패로 인한 프로세스 중단", e);
        }
    }

}
