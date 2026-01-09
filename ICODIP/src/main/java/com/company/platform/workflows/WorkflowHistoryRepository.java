package com.company.platform.workflows;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowHistoryRepository
        extends JpaRepository<WorkflowHistory, Long> {}
