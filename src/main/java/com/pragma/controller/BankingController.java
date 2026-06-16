package com.pragma.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/banking")
public class BankingController {
    @GetMapping("/test")
    public String test() {
        throw new ValidationException("Este es un error de validación");
    }
}