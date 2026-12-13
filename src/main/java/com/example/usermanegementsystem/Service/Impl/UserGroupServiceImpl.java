package com.example.usermanegementsystem.Service.Impl;

import com.example.usermanegementsystem.Entity.GroupAccount;
import com.example.usermanegementsystem.Entity.UserGroup;
import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Repository.GroupAccountRepo;
import com.example.usermanegementsystem.Repository.UserGroupRepo;
import com.example.usermanegementsystem.Repository.UsersAccountRepo;
import com.example.usermanegementsystem.Service.UserGroupService;
import com.example.usermanegementsystem.dto.Request.UserGroupCreateReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserGroupServiceImpl implements UserGroupService {

    @Autowired
    private UserGroupRepo userGroupRepo;

    @Autowired
    private UsersAccountRepo usersAccountRepo;

    @Autowired
    private GroupAccountRepo groupAccountRepo;

    @Override
    public List<UserGroup> getUserGroup() {
        return userGroupRepo.findAll();
    }
    @Override
    @Transactional
    public UserGroup addUserToGroup(Long userId, Long groupId) {
        UsersAccount user = usersAccountRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Khong tim thay user voi id la: " + userId));

        GroupAccount group = groupAccountRepo.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Khong tim thay group voi id la: " + groupId));

        if (userGroupRepo.existsByUserAccountIdAndGroupAccountId(userId, groupId)) {
            throw new RuntimeException("User da co trong group nay roi");
        }

        UserGroup userGroup = new UserGroup();
        userGroup.setUserAccount(user);
        userGroup.setGroupAccount(group);
        return userGroupRepo.save(userGroup);
    }

    @Override
    @Transactional
    public void deleteUserFromGroup(UserGroupCreateReq request) {

        GroupAccount group = groupAccountRepo.findById(request.getGroupId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhóm: " + request.getGroupId()));

        UsersAccount user = usersAccountRepo.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user với email: " + request.getUserId()));

        UserGroup userGroup = userGroupRepo.findByUserAccountIdAndGroupAccountId(user.getId(), group.getId())
                .orElseThrow(() -> new RuntimeException("User " + user.getName() + " không có trong nhóm " + group.getNameGroup()));
        userGroupRepo.delete(userGroup);
    }
}
