package com.Zcard.ecommerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consumer")
public class ConsumerController {
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Consumer!";
    }
}
