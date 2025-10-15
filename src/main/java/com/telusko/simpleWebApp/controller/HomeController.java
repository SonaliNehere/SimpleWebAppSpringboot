package com.telusko.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //it will return data. but if we remove it it will return page name
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        System.out.println("Welcome to greet");
        return "Welcome to Telusko!!!";
    }

    @RequestMapping("/about")
    public String about(){
        return "We don't teach, we Educate";
    }
}
