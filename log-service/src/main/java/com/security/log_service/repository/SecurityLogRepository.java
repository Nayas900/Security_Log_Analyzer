package com.security.log_service.repository;

import com.security.log_service.entity.SecurityLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityLogRepository extends JpaRepository<SecurityLogEntity, Long> {
}
