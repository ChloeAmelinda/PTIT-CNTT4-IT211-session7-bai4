
## 1. Input

### withdraw
- amount: số tiền rút
- otp: mã OTP xác thực

### transfer
- toUser: người nhận
- amount: số tiền chuyển
- otp: mã OTP xác thực

### getBalance
- Không cần OTP

---

## 2. Output

### OTP hợp lệ
- Cho phép thực hiện giao dịch

### OTP sai
- Trả về lỗi xác thực OTP

### OTP null hoặc rỗng
- Trả về lỗi:
  "OTP không được để trống"

### Method không có @RequiresOTP
- Không kiểm tra OTP

---

# 3. Vì sao dùng Custom Annotation tối ưu hơn Pointcut theo tên hàm?

## Cách thông thường

Ví dụ:

java
@Before("execution(* *.withdraw(..)) || execution(* *.transfer(..))")


### Nhược điểm
- Phụ thuộc tên method
- Rename method -> Aspect lỗi
- Thêm method mới phải sửa pointcut
- Khó mở rộng
- Dễ quên cấu hình bảo mật

---

# 4. Giải pháp Custom Annotation

Ví dụ:

java
@RequiresOTP
public String withdraw(...)


Aspect chỉ cần:

java
@Before("@annotation(RequiresOTP)")

### Ưu điểm
- Tách biệt security và business logic
- Không lặp code verifyOtp
- Dễ mở rộng
- Dễ bảo trì
- Không phụ thuộc tên method
- Nhìn annotation là biết method cần OTP