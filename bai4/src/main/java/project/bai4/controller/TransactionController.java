package project.bai4.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.bai4.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/withdraw")
    public String withdraw(
            @RequestParam double amount,
            @RequestParam String otp
    ) {

        return transactionService.withdraw(
                amount,
                otp
        );
    }

    @PostMapping("/transfer")
    public String transfer(
            @RequestParam String toUser,
            @RequestParam double amount,
            @RequestParam String otp
    ) {

        return transactionService.transfer(
                toUser,
                amount,
                otp
        );
    }

    @GetMapping("/balance")
    public String getBalance() {

        return transactionService.getBalance();
    }
}
