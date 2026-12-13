package com.example.usermanegementsystem.Controller;

import com.example.usermanegementsystem.Entity.UserGroup;
import com.example.usermanegementsystem.Service.UserGroupService;
import com.example.usermanegementsystem.dto.Request.UserGroupCreateReq;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group-user")
@RequiredArgsConstructor
@Validated
public class UserGroupController {

    private final UserGroupService userGroupService;

    @GetMapping
    public ResponseEntity<List<UserGroup>> getUserGroup() {
        return ResponseEntity.ok(userGroupService.getUserGroup());
    }

    @PostMapping("/add-user")
    public ResponseEntity<UserGroup> addUserToGroup(@RequestBody @Valid UserGroupCreateReq request) {
        UserGroup result = userGroupService.addUserToGroup(request.getUserId(), request.getGroupId());
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/delete-user-from-group")
    public ResponseEntity<UserGroup> deleteUserFromGroup(@RequestBody UserGroupCreateReq request) {
        userGroupService.deleteUserFromGroup(request);
        return ResponseEntity.ok(null);
    }
}
