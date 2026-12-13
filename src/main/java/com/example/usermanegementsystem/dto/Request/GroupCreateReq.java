package com.example.usermanegementsystem.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GroupCreateReq implements Serializable {
    private String groupName;
    private String groupDescription;
}
