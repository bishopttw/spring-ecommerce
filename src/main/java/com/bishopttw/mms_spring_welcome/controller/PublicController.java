package com.bishopttw.mms_spring_welcome.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicController {

    @GetMapping(value = "/")
    public String homePage() {
        return "home";
    }
}
