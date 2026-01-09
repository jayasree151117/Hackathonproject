package com.company.platform.workflows;

import com.company.platform.common.enums.WorkflowStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "workflow_instance")
@Getter @Setter
public class WorkflowInstance {

    @Id @GeneratedValue
    private Long id;

    private String workflowCode;
    private String entityType;
    private Long entityId;
    private String currentState;
}


