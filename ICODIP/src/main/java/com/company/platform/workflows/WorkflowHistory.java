package com.company.platform.workflows;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;





import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_history")
@Getter
@NoArgsConstructor
public class WorkflowHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long workflowInstanceId;

    private String fromState;

    private String toState;

    private String actionBy;

    private LocalDateTime actionAt;


    public WorkflowHistory(
            Long workflowInstanceId,
            String fromState,
            String toState,
            String actionBy
    ) {
        this.workflowInstanceId = workflowInstanceId;
        this.fromState = fromState;
        this.toState = toState;
        this.actionBy = actionBy;
        this.actionAt = LocalDateTime.now();
    }
}


