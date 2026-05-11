package com.todo.tracker.service;

import com.todo.tracker.dto.AuthResponseDto;
import com.todo.tracker.dto.LoginRequestDto;
import com.todo.tracker.dto.RegisterRequestDto;
import com.todo.tracker.entity.User;
import com.todo.tracker.exception.UserAlreadyExistsException;
import com.todo.tracker.repository.UserRepository;
import com.todo.tracker.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    @Override
    @Transactional
    public AuthResponseDto register(RegisterRequestDto dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new UserAlreadyExistsException("Username already taken");
        }
        User user = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();
        userRepository.save(user);
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        return buildAuthResponse(jwtService.generateToken(userDetails), user.getUsername());
    }

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
        UserDetails userDetails = userDetailsService.loadUserByUsername(dto.getUsername());
        return buildAuthResponse(jwtService.generateToken(userDetails), dto.getUsername());
    }

    private static AuthResponseDto buildAuthResponse(String token, String username) {
        return AuthResponseDto.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .username(username)
                .build();
    }
}
