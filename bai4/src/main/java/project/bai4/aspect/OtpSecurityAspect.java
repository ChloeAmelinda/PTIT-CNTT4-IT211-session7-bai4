package project.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import project.bai4.annotation.RequiresOTP;

@Aspect
@Component
public class OtpSecurityAspect {

    @Before("@annotation(requiresOTP)")
    public void verifyOtp(JoinPoint joinPoint,
                          RequiresOTP requiresOTP) {

        Object[] args = joinPoint.getArgs();

        String otp = null;

        // Tìm OTP trong danh sách tham số
        for (Object arg : args) {

            if (arg instanceof String str) {

                otp = str;
            }
        }

        // Bẫy dữ liệu
        if (otp == null || otp.trim().isEmpty()) {

            throw new RuntimeException(
                    "OTP không được để trống");
        }

        // OTP mẫu
        if (!otp.equals("123456")) {

            throw new RuntimeException(
                    "OTP không hợp lệ");
        }

        System.out.println("OTP hợp lệ -> cho phép giao dịch");
    }
}
