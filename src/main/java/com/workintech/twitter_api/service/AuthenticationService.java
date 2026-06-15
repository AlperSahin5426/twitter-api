package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.AppUser;
import com.workintech.twitter_api.entity.Role;
import com.workintech.twitter_api.repository.AppUserRepository;
import com.workintech.twitter_api.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class AuthenticationService {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthenticationService(AppUserRepository appUserRepository,
                                 RoleRepository roleRepository,
                                 PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser register(String userName, String email, String password) {

        String encodedPassword = passwordEncoder.encode(password);

        Optional<Role> userRole = roleRepository.findByAuthority("ROLE_USER");

        Set<Role> roles = new HashSet<>();
        userRole.ifPresent(roles::add);

        AppUser appUser = new AppUser();
        appUser.setUserName(userName);
        appUser.setEmail(email);
        appUser.setPassword(encodedPassword);
        appUser.setAuthorities(roles);

        return appUserRepository.save(appUser);
    }
}