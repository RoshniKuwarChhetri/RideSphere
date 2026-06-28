
package com.jsp.RideSphere.controller;

import com.jsp.RideSphere.dto.auth.AuthRequest;
import com.jsp.RideSphere.dto.auth.AuthResponse;
import com.jsp.RideSphere.dto.auth.LoginRequest;
import com.jsp.RideSphere.dto.auth.LoginResponse;
import com.jsp.RideSphere.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ridesphere/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> register(@RequestBody @Valid AuthRequest authRequest) {
        return ResponseEntity.ok(authService.register(authRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }




}
