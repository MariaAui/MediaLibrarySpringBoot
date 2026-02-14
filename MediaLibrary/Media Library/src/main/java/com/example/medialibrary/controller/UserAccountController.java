package com.example.medialibrary.controller;

import com.example.medialibrary.model.User;
import com.example.medialibrary.service.UserAccountService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserAccountController {

    private final UserAccountService userService;

    public UserAccountController(UserAccountService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register"; // render register.html
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password) {
        System.out.println("REGISTERING: " + username); // Debug
        userService.register(username, password);
        return "redirect:/media";
    }
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public String handleError(Exception ex) {
        ex.printStackTrace();
        return "ERROR: " + ex.getMessage();
    }

}