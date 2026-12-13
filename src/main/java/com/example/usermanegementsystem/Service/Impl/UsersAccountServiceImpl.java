package com.example.usermanegementsystem.Service.Impl;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Repository.UsersAccountRepo;
import com.example.usermanegementsystem.Service.UsersAccountService;
import com.example.usermanegementsystem.Service.spec.UserAccountSpecifications;
import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import com.example.usermanegementsystem.dto.Request.ChangePasswordRequest;
import com.example.usermanegementsystem.dto.Request.UserAccountFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
//@Transactional
public class UsersAccountServiceImpl implements UsersAccountService {

    @Autowired
    private UsersAccountRepo usersAccountRepo;

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<UsersAccount> getAll(Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());
        //Sort.by("id").acending() - sắp xếp theo id tăng dần
        //Sort.by("id").decending() - sắp xếp theo id giảm dần
        List<UsersAccount> usersAccountList = usersAccountRepo.findAll(pageable).getContent();
        log.info("Get product success!");
        return usersAccountList;
    }

    @Override
    public UsersAccount getById(Long id) {

        return usersAccountRepo.findById(id).orElse(null);
    }

    @Override
    public UsersAccount create(UsersAccount usersAccount) {
        usersAccount.setPassword(passwordEncoder.encode(usersAccount.getPassword()));
        return usersAccountRepo.save(usersAccount);
    }

    @Override
    public UsersAccount update(Long id, UsersAccount usersAccount) {
        getById(id);
        usersAccount.setId(id);
        return usersAccountRepo.save(usersAccount);
    }

    @Override
    public void delete(Long id) {
        UsersAccount usersAccount = getById(id);
        if (usersAccount != null) {
            usersAccountRepo.delete(usersAccount);
        }else{
            log.error("Delete user account with id {} has failed!", id);
            throw new RuntimeException("not.found.product");
        }
    }

    @Override
    public Boolean changePassword(ChangePasswordRequest changePasswordRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UsersAccount usersAccount = usersAccountRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không có tài khoản với username này " + username));
        if (!passwordEncoder.matches(changePasswordRequest.getOldPassword(), usersAccount.getPassword())) {
            throw new RuntimeException("Mật khẩu cũ sai");
        }
        usersAccount.setPassword(passwordEncoder.encode(changePasswordRequest.getNewPassword()));
        return true;
    }

    @Override
    public List<UsersAccount> filter(String name, String birthDate, String email, Gender gender, Status status) {
        Specification<UsersAccount> specification = Specification.allOf();

        if (name != null && !name.trim().isEmpty()) {
            specification = specification.and(UserAccountSpecifications.likeName(name));
        }

        if (gender != null) {
            specification = specification.and(UserAccountSpecifications.hasGender(gender));
        }

        if (email != null && !email.trim().isEmpty()) {
            specification = specification.and(UserAccountSpecifications.likeEmail(email));
        }

        if (status != null) {
            specification = specification.and(UserAccountSpecifications.hasStatus(status));
        }

        if (birthDate != null && !birthDate.trim().isEmpty()) {
                LocalDate date = LocalDate.parse(birthDate.trim());
                specification = specification.and(UserAccountSpecifications.hasBirthdate(date));
        }

        return usersAccountRepo.findAll(specification);
    }


    //    @Override
//    public List<UsersAccount> filter(String name, String birthDate, String email, Gender gender, Status status) {
//        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
//        CriteriaQuery<UsersAccount> query = criteriaBuilder.createQuery(UsersAccount.class);
//        Root<UsersAccount> root = query.from(UsersAccount.class);
//        List<Predicate> predicates = new ArrayList<>();
//
//        if (name != null && !name.isEmpty()){
//            Predicate predicate = criteriaBuilder.like(root.get("name"), "%" + name + "%");
//            predicates.add(predicate);
//        }
//
//        if (birthDate != null && !birthDate.isEmpty()){
//            LocalDate date = LocalDate.parse(birthDate);
//            Predicate predicate = criteriaBuilder.equal(root.get("birthdate"), date);
//            predicates.add(predicate);
//        }
//
//        if (email != null && !email.isEmpty()){
//            Predicate predicate = criteriaBuilder.like(root.get("email"), "%" + email + "%");
//            predicates.add(predicate);
//        }
//
//        if (gender != null){
//            Predicate predicate = criteriaBuilder.equal(root.get("gender"), gender);
//            predicates.add(predicate);
//        }
//
//        if (status != null){
//            Predicate predicate = criteriaBuilder.equal(root.get("status"), status);
//            predicates.add(predicate);
//        }
//
//        query.where(predicates.toArray(new Predicate[0]));
//        List<UsersAccount> usersAccountList = entityManager.createQuery(query).getResultList();
//        return usersAccountList;
//    }
//}
}