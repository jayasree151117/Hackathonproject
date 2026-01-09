package com.company.platform.audit;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;

import java.time.Instant;

@Entity
@Getter
public class AuditLog {

    @Id
    @GeneratedValue
    private Long id;

    private String entity;
    private Long entityId;
    private String action;
    private String actor;
    private Instant at;

    protected AuditLog() {}

    public AuditLog(String e, Long id, String a, String actor) {
        this.entity = e;
        this.entityId = id;
        this.action = a;
        this.actor = actor;
        this.at = Instant.now();
    }
}

