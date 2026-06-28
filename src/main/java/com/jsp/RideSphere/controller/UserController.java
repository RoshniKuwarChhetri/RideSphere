
package com.jsp.RideSphere.controller;

import com.jsp.RideSphere.dto.response.UserProfileResponse;
import com.jsp.RideSphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ridesphere/users")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public  UserProfileResponse profile(
            Authentication auth) {

        return userService
                .getProfile(auth.getName());

    }


}
