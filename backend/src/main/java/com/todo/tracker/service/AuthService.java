package com.todo.tracker.service;

import com.todo.tracker.dto.AuthResponseDto;
import com.todo.tracker.dto.LoginRequestDto;
import com.todo.tracker.dto.RegisterRequestDto;

public interface AuthService {
    AuthResponseDto register(RegisterRequestDto dto);

    AuthResponseDto login(LoginRequestDto dto);
}
