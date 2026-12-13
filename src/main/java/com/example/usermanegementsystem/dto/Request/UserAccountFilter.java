package com.example.usermanegementsystem.dto.Request;

import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Getter
@Setter
public class UserAccountFilter {
    //@JsonProperty("birth_date")
//    @RequestParam(name = "name", required = false ) String name,
//    @RequestParam (name = "birth_date", required = false) String birthDate,
//    @RequestParam (name = "email", required = false) String email,
//    @RequestParam (name = "gender", required = false)
//    Gender gender,
//    @RequestParam (name = "status", required = false)
//    Status status
    private String name;
    private String birthDate;
    private String email;
    private Gender gender;
    private Status status;
}
