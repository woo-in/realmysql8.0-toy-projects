package com.loanserver.controller;

import com.loanserver.service.LoanExecutionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/loan")
public class LoanController {

    private final LoanExecutionService loanExecutionService;

    public LoanController(LoanExecutionService loanExecutionService) {
        this.loanExecutionService = loanExecutionService;
    }

    @GetMapping
    public String index() {
        return "loan-index";
    }

    @PostMapping("/execute")
    public String executeLoan(
            @RequestParam String customerName,
            @RequestParam BigDecimal amount,
            RedirectAttributes redirectAttributes) {

        try {
            loanExecutionService.execute(customerName, amount);
            // 성공 시 메시지 전달
            redirectAttributes.addFlashAttribute("message", "✅ 대출 실행 및 이체 성공!");
        } catch (Exception e) {
            // 실패 시 에러 메시지 전달 (트랜잭션 롤백 확인용)
            redirectAttributes.addFlashAttribute("error", "❌ 대출 실패: " + e.getMessage());
        }

        return "redirect:/loan";
    }

}
