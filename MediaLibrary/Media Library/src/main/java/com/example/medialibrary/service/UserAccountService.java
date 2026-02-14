package com.example.medialibrary.service;

import com.example.medialibrary.model.User;
import com.example.medialibrary.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserAccountService {
    private final List<User> users = new ArrayList<>();
@Autowired
    private UserRepository userRepository;
    public void register(User user) {
        users.add(user);
    }
    public void register(String username, String password) {
        User user = new User(username, password);
        userRepository.save(user);
    }


    public List<User> getAllUsers() {
        return users;
    }
}
