package com.company.platform.users;

import com.company.platform.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public User create(@RequestBody User user, Authentication auth) {
        UserPrincipal principal = (UserPrincipal) auth.getPrincipal(); // ✅ now your class
        return service.create(user, principal);
    }
}


