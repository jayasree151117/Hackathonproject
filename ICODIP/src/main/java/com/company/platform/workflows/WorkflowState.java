package com.company.platform.workflows;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "workflow_state")
@Getter
@Setter
public class WorkflowState {

    @Id
    @GeneratedValue
    private Long id;

    private Long workflowId;
    private String stateCode;
    private boolean terminal;
}

