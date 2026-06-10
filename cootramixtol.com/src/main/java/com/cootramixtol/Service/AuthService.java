package com.cootramixtol.Service;

import com.cootramixtol.Dtos.request.LoginRequest;
import com.cootramixtol.Dtos.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}