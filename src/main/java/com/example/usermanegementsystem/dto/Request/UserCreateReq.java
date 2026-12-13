package com.example.usermanegementsystem.dto.Request;

import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateReq {
    @NotBlank(message = "Làm ơn điền cho tôi cái name")
    private String nameUser;
    private String birthDate;
    private String email;
    private Gender gender;
    private Status status;
}
