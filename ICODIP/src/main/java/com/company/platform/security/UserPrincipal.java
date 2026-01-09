package com.company.platform.security;


import com.company.platform.common.enums.RoleType;
import com.company.platform.users.User;
import com.company.platform.users.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Set;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
public class UserPrincipal {

    private final Long id;
    private final String username;
    private final Set<RoleType> roles;

    public boolean hasRole(RoleType role) {
        return roles.contains(role);
    }

    public static UserPrincipal from(User user) {
        return new UserPrincipal(
                user.getId(),
                user.getUsername(),
                user.getRoles()
                        .stream()
                        .map(Role::getName) // now returns RoleType
                        .collect(Collectors.toSet())
        );
    }
}




