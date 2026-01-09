package com.company.platform.workflows;

import com.company.platform.common.enums.RoleType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "workflow_transition")
@Getter
@Setter
public class WorkflowTransition {

    @Id
    @GeneratedValue
    private Long id;

    private Long workflowId;
    private String fromState;
    private String toState;

    @Enumerated(EnumType.STRING)
    private RoleType requiredRole;
}

