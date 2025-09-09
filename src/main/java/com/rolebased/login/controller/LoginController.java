package com.rolebased.login.controller;

import com.rolebased.login.dto.LoginRequest;
import com.rolebased.login.dto.LoginResponse;
import com.rolebased.login.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
//public class LoginController {
//
//    @Autowired
//    private LoginService loginService;
//
//    @PostMapping("/doLogin")
//    public ResponseEntity<LoginResponse> doLogin(@RequestBody LoginRequest loginRequest) {
//        LoginResponse loginResponse = new LoginResponse();
//        loginResponse.setToken("tokenDetails");
//
//        String results = loginService.doLogin(loginRequest);
//        return new ResponseEntity<>(loginResponse, HttpStatus.CREATED);
//    }
//}

public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/doLogin")
    public ResponseEntity<LoginResponse> doLogin(@RequestBody LoginRequest loginRequest) {
        System.out.println("Login endpoint hit with username: " + loginRequest.getUsername()); // Add logging

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken("tokenDetails");

        String results = loginService.doLogin(loginRequest);
        System.out.println("Login result: " + results); // Add logging

        return new ResponseEntity<>(loginResponse, HttpStatus.OK); // Changed to OK instead of CREATED
    }

    // Add a test endpoint
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Server is working!");
    }
}
