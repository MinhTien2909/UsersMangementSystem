package com.example.usermanegementsystem.Service.spec;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class UserAccountSpecifications {

    public static Specification<UsersAccount> likeName(String name) {
        return (root, query, cb) -> {
            if (name == null || name.trim().isEmpty()) {
                return cb.conjunction();
            }
            return cb.like(root.get("name"), "%" + name.trim() + "%");
        };
    }

    public static Specification<UsersAccount> hasGender(Gender gender) {
        return (root, query, cb) -> {
            if (gender == null) {
                return cb.conjunction();
            }
            return cb.equal(root.get("gender"), gender);
        };
    }

    public static Specification<UsersAccount> likeEmail(String email) {
        return (root, query, cb) -> {
            if (email == null || email.trim().isEmpty()) {
                return cb.conjunction();
            }
            return cb.like(root.get("email"), "%" + email.trim() + "%");
        };
    }

    public static Specification<UsersAccount> hasStatus(Status status) {
        return (root, query, cb) -> {
            if (status == null) {
                return cb.conjunction();
            }
            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<UsersAccount> hasBirthdate(LocalDate birthdate) {
        return (root, query, cb) -> {
            if (birthdate == null) {
                return cb.conjunction();
            }
            return cb.equal(root.get("birthdate"), birthdate);
        };
    }
}
