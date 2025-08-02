package com.Sunit.SpringSecurityyDemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/")
    public String greet(){
        return "Welcome to Spring Project";
    }

    @GetMapping("/home")
    public String greet2(){
        return "Welcome to Home";
    }

}
