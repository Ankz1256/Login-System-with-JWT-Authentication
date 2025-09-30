package com.Ankita.LoginSystem.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Controller {

    @GetMapping("/")
    public String greet(HttpServletRequest request) {
        return "Welcome to My Page " + request.getSession().getId();

    }
}
