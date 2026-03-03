package com.bishopttw.mms_spring_welcome.controller;

import com.bishopttw.mms_spring_welcome.data.Product;
import com.bishopttw.mms_spring_welcome.data.ProductData;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping(value = "/shop")
public class ProductController {
      @GetMapping
      public String shopPage(Model model){

          List<Product> products = ProductData.getProducts();
          model.addAttribute("products", products);
          return "shop";
      }
}
