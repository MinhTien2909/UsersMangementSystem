package com.example.usermanegementsystem.dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequest {

    @NotBlank(message = "Số đường không để trống")
    private String street;

    @NotBlank(message = "Thành phố không được để trống")
    private String city;

    @NotBlank(message = "Quận không được để trôống")
    private String state;

    @NotBlank(message = "Số Zip không được để trống")
    @Pattern(regexp = "^\\d{5,}$", message = "Số ZIP phải đúng định dạng 5 số")
    private String zipCode;
}
