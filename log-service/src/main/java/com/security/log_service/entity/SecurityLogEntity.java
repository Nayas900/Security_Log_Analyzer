package com.security.log_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "security_logs")
public class SecurityLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String message;

    private LocalDateTime receivedAt;

    public SecurityLogEntity() {}

    public SecurityLogEntity(String message, LocalDateTime receivedAt) {
        this.message = message;
        this.receivedAt = receivedAt;
    }

    public Long getId() { return id; }
    public String getMessage() { return message; }
    public LocalDateTime getReceivedAt() { return receivedAt; }
}
