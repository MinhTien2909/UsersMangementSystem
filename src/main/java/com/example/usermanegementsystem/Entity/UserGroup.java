package com.example.usermanegementsystem.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.service.registry.HttpServiceGroupConfigurer;

@Entity
@Table(name = "users_group_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "group_id")
    private GroupAccount groupAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "user_id")
    private UsersAccount userAccount;


}
