package com.example.usermanegementsystem.Config;

import com.example.usermanegementsystem.Entity.UsersAccount;
import com.example.usermanegementsystem.Repository.UsersAccountRepo;
import com.example.usermanegementsystem.common.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import java.util.Optional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomizeUserDetailService implements UserDetailsService {

    private final UsersAccountRepo usersAccountRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UsersAccount> usersAccount = usersAccountRepo.findByUsername(username);
        if(usersAccount.isEmpty() ){
            throw new UsernameNotFoundException("Khong tim thay username : " + username);
        }
        UsersAccount user = usersAccount.get();
        Role role = user.getRole();
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role.toString());
        return new User(user.getUsername(), user.getPassword(), List.of(authority));
    }
}