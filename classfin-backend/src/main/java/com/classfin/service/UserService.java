package com.classfin.service;

import com.classfin.dto.request.UserRequest;
import com.classfin.dto.response.UserResponse;

public interface UserService {

    UserResponse registerUser(UserRequest request);
}
