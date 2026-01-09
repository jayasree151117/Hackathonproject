package com.company.platform.workflows;

import com.company.platform.audit.AuditService;
import com.company.platform.common.BusinessException;
import com.company.platform.security.UserPrincipal;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WorkflowEngine {

    private final WorkflowDefinitionRepository definitionRepo;
    private final WorkflowTransitionRepository transitionRepo;
    private final WorkflowInstanceRepository instanceRepo;
    private final WorkflowHistoryRepository historyRepo;
    private final AuditService auditService;

    @Transactional
    public void transition(
            String workflowCode,
            String entityType,
            Long entityId,
            String targetState,
            UserPrincipal actor
    ) {

        WorkflowDefinition def = definitionRepo
                .findByCodeAndActiveTrue(workflowCode)
                .orElseThrow(() -> new BusinessException(
                        "WF_NOT_FOUND", "Workflow not active"));

        WorkflowInstance instance = instanceRepo
                .findByEntityTypeAndEntityId(entityType, entityId)
                .orElseThrow(() -> new BusinessException(
                        "WF_INSTANCE_NOT_FOUND", "Workflow instance missing"));

        WorkflowTransition transition = transitionRepo
                .findByWorkflowIdAndFromStateAndToState(
                        def.getId(),
                        instance.getCurrentState(),
                        targetState
                )
                .orElseThrow(() -> new BusinessException(
                        "INVALID_TRANSITION", "Transition not allowed"));

        if (!actor.hasRole(transition.getRequiredRole())) {
            throw new AccessDeniedException("Role not allowed");
        }

        String from = instance.getCurrentState();
        instance.setCurrentState(targetState);
        instanceRepo.save(instance);

        historyRepo.save(new WorkflowHistory(
                instance.getId(), from, targetState, actor.getUsername()
        ));

        auditService.log(
                "WORKFLOW",
                instance.getId(),
                from + " -> " + targetState,
                actor.getUsername()
        );
    }
}


