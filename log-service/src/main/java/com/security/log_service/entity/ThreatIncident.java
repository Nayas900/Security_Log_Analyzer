package com.security.log_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "threat_incidents")
public class ThreatIncident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String logMessage;

    @Column(columnDefinition = "TEXT")
    private String aiExplanation;

    private LocalDateTime detectedAt;

    public ThreatIncident() {}

    public ThreatIncident(String logMessage, String aiExplanation, LocalDateTime detectedAt) {
        this.logMessage = logMessage;
        this.aiExplanation = aiExplanation;
        this.detectedAt = detectedAt;
    }

    public Long getId() { return id; }
    public String getLogMessage() { return logMessage; }
    public String getAiExplanation() { return aiExplanation; }
    public LocalDateTime getDetectedAt() { return detectedAt; }
}
