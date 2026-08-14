package com.venkatesh.banking;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    UserService service;

    // ================= LOGIN PAGE =================

    @GetMapping("/login")
    public String loginPage(){

        return "login";
    }

    // ================= REGISTER PAGE =================

    @GetMapping("/register")
    public String registerPage(){

        return "register";
    }

    // ================= REGISTER USER =================

    @PostMapping("/registerUser")
    public String registerUser(User user){

        service.register(user);

        return "redirect:/login";
    }

    // ================= LOGIN USER =================

    @PostMapping("/loginUser")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session){

        boolean status = service.login(email, password);

        if(status){

            User user = service.getUserByEmail(email);

            session.setAttribute("username", user.getUsername());

            return "redirect:/";
        }

        return "login";
    }

    // ================= LOGOUT =================

    @GetMapping("/logout")
    public String logout(HttpSession session){

        session.invalidate();

        return "redirect:/login";
    }
}