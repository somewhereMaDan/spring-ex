package com.dev_madan.store.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @Value("${spring.application.name}")
    private String appName;

    @RequestMapping("/")
    public String home(Model model) {
        model.addAttribute("name", "Madan");
        System.out.println("The appName is: " + appName);
//        return "index.html";
        return "index"; // we removed .html so spring can know we are working with thymeleaf
    }
}
