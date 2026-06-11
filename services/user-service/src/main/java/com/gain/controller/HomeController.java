package com.gain.controller;


import com.gain.payload.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    @GetMapping("/home")
    public ApiResponse HomeController() {

        ApiResponse apiResponse = new ApiResponse("hey param");
        return apiResponse;

    }
}
