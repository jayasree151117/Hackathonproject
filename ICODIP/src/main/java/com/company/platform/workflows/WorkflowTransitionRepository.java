package com.company.platform.workflows;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkflowTransitionRepository
        extends JpaRepository<WorkflowTransition, Long> {
    Optional<WorkflowTransition> findByWorkflowIdAndFromStateAndToState(
            Long workflowId, String from, String to);
}
