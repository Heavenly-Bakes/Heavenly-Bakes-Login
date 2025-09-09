package com.rolebased.login.service;

import com.rolebased.login.dto.LoginRequest;
import com.rolebased.login.dto.User;
import com.rolebased.login.repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginRepository loginRepository;

    @Override
    public String doLogin(LoginRequest loginRequest) {
        Optional<User> user = loginRepository.findByUsername(loginRequest.getUsername());

        if (user.isPresent()) {
            return "User details found";
        }
        return "User details not found";
    }
}
