package com.rolebased.login.service;

import com.rolebased.login.dto.LoginRequest;

public interface LoginService {
    String doLogin(LoginRequest loginRequest);
}
