package com.jsp.RideSphere.service;

import com.jsp.RideSphere.dto.response.UserProfileResponse;

public interface UserService {

    UserProfileResponse getProfile(String name);
}