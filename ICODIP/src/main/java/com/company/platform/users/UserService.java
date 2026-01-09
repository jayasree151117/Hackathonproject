package com.company.platform.users;

import com.company.platform.common.BusinessException;
import com.company.platform.common.enums.RoleType;
import com.company.platform.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public User create(User user, UserPrincipal actor) {
        if (!actor.hasRole(RoleType.ADMIN))
            throw new AccessDeniedException("Admin only");
        return repo.save(user);
    }

    public void deactivate(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "User not found"));
        user.setActive(false);
    }
}

