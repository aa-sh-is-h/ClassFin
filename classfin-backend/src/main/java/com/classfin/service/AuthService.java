package com.classfin.service;

import com.classfin.dto.request.LoginRequest;
import com.classfin.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse login(LoginRequest request);
}
