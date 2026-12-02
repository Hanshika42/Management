package com.event.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/users")
public class usercontroller{
    @GetMapping('/health')
    public String getHealth()
    {
        return "server is running";
    }
    @GetMapping('/register')
    public ResponseEntity<ApiResponse> userresponse register()(@request)
    {
        return "server is running";
    }
}
