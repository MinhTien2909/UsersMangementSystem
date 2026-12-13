package com.example.usermanegementsystem.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserRequest {

    @NotBlank(message = "Username không được để trống")
    @Size(min = 3, max = 20, message = "Username quá ngắn hoặc quá dài")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Username chỉ được dùng kí tự chữ hoặc số")
    private String username;


    @NotBlank(message = "Mật khẩu không đc để trống")
    @Size(min = 8, message = "Mật khẩu bắt buộc phải dài hơn 8 kí tự")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
        message = "Mật khẩu bao gồm ít nhất 8 ký tự, tối thiểu 1 chữ, 1 số và 1 kí tự đặc biệt"
    )
    private String password;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email sai cú pháp")
    private String email;

    @NotBlank(message = "Tên của bạn không được để trống")
    @Size(max = 100, message = "Tên của bạn không được dài quá 100 kí tự")
    private String fullName;

    @NotBlank(message = "Số điện thoại của bạn không được để trống")
    @Pattern(
        regexp = "^(\\+?[0-9]{1,4}[- ]?)?[0-9]{9,11}$",
        message = "Số điện thoại bắt buộc phải theo định dạng ( +84998877665 hoặc 0998877665)"
    )
    private String phoneNumber;

    @NotNull(message = "Ngày tháng năm sinh không đc để trống")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    @NotNull(message = "Địa chỉ không đc để trống")
    @Valid
    private AddressRequest address;

    @AssertTrue(message = "Bạn phải đồng ý với điều khoản để tiếp tục")
    private Boolean agreeToTerms;

    @Pattern(regexp = "^(MALE|FEMALE|UFO)?$", message = "Bạn phải là Nam hoặc Nữ hoặc Người ngoài hành tinh")
    private String gender;


    private String securityQuestion;
    private String securityAnswer;

    @AssertTrue(message = "Câu hỏi bảo mật và câu trả lời không được để trống")
    @JsonIgnore
    public boolean isSecurityAnswerValid() {
        if (securityQuestion != null && !securityQuestion.trim().isEmpty()) {
            return securityAnswer != null && !securityAnswer.trim().isEmpty();
        }
        return true;
    }
}
