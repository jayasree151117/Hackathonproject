package com.company.platform.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository repo;

    public void log(String entity, Long id, String action, String actor) {
        repo.save(new AuditLog(entity, id, action, actor));
    }
}

