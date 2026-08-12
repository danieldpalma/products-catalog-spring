package com.danieldpalma.login.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckHealthController {
    @GetMapping("/")
    public String Check() {
        return "Ok.";
    }
}
