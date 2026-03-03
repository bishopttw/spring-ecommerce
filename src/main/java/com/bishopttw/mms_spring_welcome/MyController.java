package com.bishopttw.mms_spring_welcome;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping(value = "/products")
public class MyController {


        @GetMapping(value = "/shop")
        public String shopPage() {
            return "shop";
        }

        @GetMapping(value = "/profile")
        public String profilePage() {
           return "user-profile";
        }
}
