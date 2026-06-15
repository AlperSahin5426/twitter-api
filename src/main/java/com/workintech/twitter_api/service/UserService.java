package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    User save(User user);
    User findById(Long id);
    User findByEmail(String email);
    List<User> findAll();
    void delete(Long id);
}
