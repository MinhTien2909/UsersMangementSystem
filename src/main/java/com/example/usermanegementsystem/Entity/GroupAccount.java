package com.example.usermanegementsystem.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "group_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class GroupAccount implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name_group")
    private String nameGroup;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "groupAccount")
    private List<GroupAccount> groupAccounts;

}
