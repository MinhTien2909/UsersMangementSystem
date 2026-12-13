package com.example.usermanegementsystem.Controller;

import com.example.usermanegementsystem.Entity.GroupAccount;
import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Service.GroupAccountService;
import com.example.usermanegementsystem.dto.Request.GroupCreateReq;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group")
@RequiredArgsConstructor
public class GroupAccountController {

    private final GroupAccountService groupAccountService;

    @GetMapping
    public ResponseEntity<List<GroupAccount>> getAll() {
        List<GroupAccount> list = groupAccountService.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupAccount> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(groupAccountService.getOne(id));
    }

    @PostMapping()
    public ResponseEntity<GroupAccount> createGroup(@RequestBody GroupAccount groupAccount) {
        return ResponseEntity.ok(groupAccountService.createGroup(groupAccount));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupAccount> updateGroup(@PathVariable Long id, @RequestBody GroupAccount groupAccount) {
        return ResponseEntity.ok(groupAccountService.updateGroup(id, groupAccount));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GroupAccount> deleteGroup(@PathVariable Long id) {
        groupAccountService.deleteGroup(id);
        return ResponseEntity.ok(null);
    }
}
