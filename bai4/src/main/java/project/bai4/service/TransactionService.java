package project.bai4.service;

import org.springframework.stereotype.Service;
import project.bai4.annotation.RequiresOTP;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {

        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(String toUser,
                           double amount,
                           String otp) {

        return "Chuyển khoản thành công";
    }

    public String getBalance() {

        return "Số dư hiện tại: 20,000,000 VND";
    }
}
