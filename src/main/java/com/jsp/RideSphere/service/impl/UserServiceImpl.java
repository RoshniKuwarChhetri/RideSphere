
package com.jsp.RideSphere.service.impl;

import com.jsp.RideSphere.dto.response.UserProfileResponse;
import com.jsp.RideSphere.entity.User;
import com.jsp.RideSphere.exception.UserNotFoundException;
import com.jsp.RideSphere.repository.UserRepository;
import com.jsp.RideSphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    @Override
    public UserProfileResponse getProfile(String name) {
        User user=userRepository.findByEmail(name).orElseThrow(()->new
                UserNotFoundException("user not found"));
        return new UserProfileResponse(user);
    }
}
