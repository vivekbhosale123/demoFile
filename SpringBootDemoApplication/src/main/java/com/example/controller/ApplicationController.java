package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/")
public class ApplicationController {

    @GetMapping
    public String SayHello()
    {
        return "Welcome to the Orchid College Workshop";
    }


    @GetMapping("/address")
    public String SayAddress()
    {
        return "MH 13  SOLAPUR";
    }

}
