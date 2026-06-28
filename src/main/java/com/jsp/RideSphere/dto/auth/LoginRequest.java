package com.jsp.RideSphere.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Nullable
public class LoginRequest {
    @NotBlank(message="Email is required")
    @Email(message="Invalid email requeired")
    private String email;
    @NotBlank(message = "password is required")
    private String password;



}
