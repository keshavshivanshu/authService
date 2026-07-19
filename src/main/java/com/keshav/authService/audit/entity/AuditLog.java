package com.keshav.authService.audit.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.keshav.authService.common.entity.BaseEntity;
import com.keshav.authService.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.net.InetAddress;
import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "audit_logs")
public class AuditLog extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false, length = 100)
    private String action;

    @Column(name = "resource_type", nullable = false, length = 100)
    private String resourceType;

    @Column(name = "resource_id")
    private UUID resourceId;

    @Column(name = "ip_address")
    private InetAddress ipAddress;

    @Column(name = "user_agent", columnDefinition = "TEXT")
    private String userAgent;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "metadata", columnDefinition = "jsonb")
    private JsonNode metadata;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static AuditLog create(
            User user,
            String action,
            String resourceType,
            UUID resourceId,
            InetAddress ipAddress,
            String userAgent,
            JsonNode metadata
    ) {
        AuditLog log = new AuditLog();

        log.user = user;
        log.action = action;
        log.resourceType = resourceType;
        log.resourceId = resourceId;
        log.ipAddress = ipAddress;
        log.userAgent = userAgent;
        log.metadata = metadata;
        log.createdAt = Instant.now();

        return log;
    }
}