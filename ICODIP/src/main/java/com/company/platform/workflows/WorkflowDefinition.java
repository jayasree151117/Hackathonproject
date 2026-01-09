package com.company.platform.workflows;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "workflow_definition")
@Getter
@Setter
public class WorkflowDefinition {

    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    private String description;
    private boolean active;
}

