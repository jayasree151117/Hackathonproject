package com.company.platform.auth;

import com.company.platform.auth.dto.LoginRequest;
import com.company.platform.auth.dto.LoginResponse;
import com.company.platform.common.BusinessException;
import com.company.platform.security.JwtTokenProvider;
import com.company.platform.security.UserPrincipal;
import com.company.platform.users.User;
import com.company.platform.users.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repo;
    private final JwtTokenProvider provider;

    public LoginResponse login(LoginRequest req) {
        User user = repo.findByUsernameAndActiveTrue(req.getUsername())
                .orElseThrow(() -> new BusinessException("LOGIN_FAILED", "Invalid credentials"));

        if (!user.getPassword().equals(req.getPassword()))
            throw new BusinessException("LOGIN_FAILED", "Invalid credentials");

        return new LoginResponse(provider.generate(UserPrincipal.from(user)));
    }
}

