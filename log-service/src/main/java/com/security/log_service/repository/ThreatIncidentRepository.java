package com.security.log_service.repository;

import com.security.log_service.entity.ThreatIncident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ThreatIncidentRepository extends JpaRepository<ThreatIncident, Long> {
}
