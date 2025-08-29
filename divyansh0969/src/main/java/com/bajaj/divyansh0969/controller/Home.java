package com.bajaj.divyansh0969.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class Home {
    @GetMapping("/")
    public String homeC(){
        return "index";
    }
}
