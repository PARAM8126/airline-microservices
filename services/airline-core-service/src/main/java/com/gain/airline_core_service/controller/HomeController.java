package com.gain.airline_core_service.controller;


import com.gain.payload.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public ApiResponse homeController() {
        return new ApiResponse("Welcome to the core service home controller");
    }
}
