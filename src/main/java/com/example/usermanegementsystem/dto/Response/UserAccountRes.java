package com.example.usermanegementsystem.dto.Response;

import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
public class UserAccountRes implements Serializable {
    private long id;

    private String name;

    private LocalDate birthDate;

    private String email;

}
