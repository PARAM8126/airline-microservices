package com.gain.fight_ops_service.controller;


import com.gain.payload.response.ApiResponse;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeControlller {
    public ApiResponse homeController() {

        ApiResponse apiResponse=  new ApiResponse( "Welcome to Flight Ops Service");
        return apiResponse;
    }
}
