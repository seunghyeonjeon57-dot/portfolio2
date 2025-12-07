package com.example.portfolio2.controller;

import com.example.portfolio2.dto.user.UserCreateRequest;
import com.example.portfolio2.dto.user.UserResponse;
import com.example.portfolio2.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 홈에서 회원가입 버튼 클릭 시 register.html 보여주기
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register"; // register.html 렌더링
    }

    @PostMapping("/signup")
    public String signupSubmit(@ModelAttribute UserCreateRequest request, Model model) {
        UserResponse response = userService.signup(request);
        model.addAttribute("user", response);
        return "login"; // 회원가입 후 로그인 페이지로 이동
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login"; // login.html 렌더링
    }
    @GetMapping("/about")
    public String aboutmePage(){
        return "about";
    }
}
