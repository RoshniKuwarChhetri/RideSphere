package com.jsp.RideSphere.service;

import com.jsp.RideSphere.dto.auth.AuthRequest;
import com.jsp.RideSphere.dto.auth.AuthResponse;
import com.jsp.RideSphere.dto.auth.LoginRequest;
import com.jsp.RideSphere.dto.auth.LoginResponse;

public interface AuthService {

    AuthResponse register(AuthRequest authRequest);
    LoginResponse login(LoginRequest loginRequest);


}