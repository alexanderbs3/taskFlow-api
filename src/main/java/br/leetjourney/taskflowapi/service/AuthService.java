package br.leetjourney.taskflowapi.service;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.domain.enums.UserRole;
import br.leetjourney.taskflowapi.dto.request.LoginRequest;
import br.leetjourney.taskflowapi.dto.request.RegisterRequest;
import br.leetjourney.taskflowapi.dto.response.AuthResponse;
import br.leetjourney.taskflowapi.dto.response.UserResponse;
import br.leetjourney.taskflowapi.mapper.UserMapper;
import br.leetjourney.taskflowapi.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserService userService;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        User user = userMapper.toEntity(request);
        user.setRole(UserRole.ROLE_USER);

        User saved = userService.create(user);
        String token = jwtService.generateToken(saved);
        UserResponse userResponse = userMapper.toResponse(saved);

        return AuthResponse.of(token, userResponse);
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()));

        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        UserResponse userResponse = userMapper.toResponse(user);

        return AuthResponse.of(token, userResponse);
    }

}
