package com.company.platform.workflows;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkflowDefinitionRepository
        extends JpaRepository<WorkflowDefinition, Long> {
    Optional<WorkflowDefinition> findByCodeAndActiveTrue(String code);
}




