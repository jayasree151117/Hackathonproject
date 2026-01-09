package com.company.platform.users;

import com.company.platform.common.enums.RoleType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;




@Entity
@Table(name = "roles")
@Getter
@Setter
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private RoleType name;
}




