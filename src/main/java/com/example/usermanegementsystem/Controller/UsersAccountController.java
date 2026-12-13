package com.example.usermanegementsystem.Controller;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Service.UsersAccountService;
import com.example.usermanegementsystem.common.BaseResponse;
import com.example.usermanegementsystem.common.Gender;
import com.example.usermanegementsystem.common.Status;
import com.example.usermanegementsystem.dto.Request.*;
import com.example.usermanegementsystem.dto.Response.UserAccountRes;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.query.Page;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UsersAccountController {
    //private final Logger logger = LoggerFactory.getLogger(UsersAccountController.class);

    private final UsersAccountService usersAccountService;

    private final ModelMapper modelMapper;

    @GetMapping("/filter")
    @PreAuthorize("hasAnyRole('USER')")
    public ResponseEntity<List<UsersAccount>> filter(@ModelAttribute UserAccountFilter userAccountFilter) {
        List<UsersAccount> usersAccountList = usersAccountService.filter(userAccountFilter.getName(), userAccountFilter.getBirthDate(),userAccountFilter.getEmail(),userAccountFilter.getGender(),userAccountFilter.getStatus());
        return ResponseEntity.ok(usersAccountList);
    }

    @GetMapping()
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<List<UserAccountRes>> getUsers(@RequestParam (name = "page_size") Integer pageSize,
                                                         @RequestParam (name = "page_number") Integer pageNumber){
        log.info("Get by params pageSize: {}, pageNumber: {}", pageSize, pageNumber);
        List<UsersAccount> usersAccount = usersAccountService.getAll(pageSize, pageNumber);
        log.info("Get product successfully");
        List<UserAccountRes> userAccountResList = modelMapper.map(usersAccount, new TypeToken<List<UserAccountRes>>(){}.getType());

        //List<UserAccountRes> userAccountResList = new ArrayList<>();
        //for (int i = 0; i < usersAccount.size(); i++) {
            //UsersAccount usersAccount1 = usersAccount.get(i);
            //UserAccountRes userAccountRes = modelMapper.map(usersAccount, UserAccountRes.class);
            //userAccountResList.add(userAccountRes);
        //}

        return ResponseEntity.ok(userAccountResList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAccountRes> getById(@PathVariable Long id){
        UsersAccount usersAccount = usersAccountService.getById(id);
        UserAccountRes userAccountRes = modelMapper.map(usersAccount, UserAccountRes.class);

        //UserAccountRes userAccountRes = new UserAccountRes();
        //userAccountRes.setNameUser(usersAccount.getName());
        //userAccountRes.setBirthDate(usersAccount.getBirthdate());
        //userAccountRes.setEmail(usersAccount.getEmail());

        return ResponseEntity.ok(userAccountRes);
    }

    @PostMapping("/create")

    public ResponseEntity<UsersAccount> create(@RequestBody UsersAccount usersAccount){
        return ResponseEntity.ok(usersAccountService.create(usersAccount));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsersAccount> update(@PathVariable Long id ,@RequestBody UsersAccount usersAccount){
        return ResponseEntity.ok(usersAccountService.update(id , usersAccount));
    }

    @PutMapping("/change-password")
    public ResponseEntity<BaseResponse<Boolean>> changePassword(@RequestBody @Valid ChangePasswordRequest changePasswordRequest){
        return ResponseEntity.ok(new BaseResponse<>(usersAccountService.changePassword(changePasswordRequest),"Change password success"));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<UsersAccount> delete(@PathVariable Long id){
        usersAccountService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserRequest> register(@RequestBody @Valid RegisterUserRequest request) {
        return ResponseEntity.ok(request);
    }

}
