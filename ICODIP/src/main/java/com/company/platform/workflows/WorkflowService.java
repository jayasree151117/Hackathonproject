package com.company.platform.workflows;

import com.company.platform.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkflowService {

    private final WorkflowEngine engine;

    public void approveInvoice(Long invoiceId, UserPrincipal actor) {
        engine.transition(
                "INVOICE_APPROVAL",
                "INVOICE",
                invoiceId,
                "APPROVED",
                actor
        );
    }
}

