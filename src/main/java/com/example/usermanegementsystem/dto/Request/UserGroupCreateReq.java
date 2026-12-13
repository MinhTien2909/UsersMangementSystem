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
public class UserGroupCreateReq implements Serializable {
        private Long userId;
        private Long groupId;
}
