package com.company.platform.workflows;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowRepository
        extends JpaRepository<WorkflowInstance, Long> {}

