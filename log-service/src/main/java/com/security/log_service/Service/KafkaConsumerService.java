package com.security.log_service.Service;

import com.security.log_service.ai.ThreatAnalysisService;
import com.security.log_service.document.SecurityLogDocument;
import com.security.log_service.entity.SecurityLogEntity;
import com.security.log_service.entity.ThreatIncident;
import com.security.log_service.repository.SecurityLogElasticRepository;
import com.security.log_service.repository.SecurityLogRepository;
import com.security.log_service.repository.ThreatIncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class KafkaConsumerService {

    @Autowired
    private SecurityLogRepository repository;

    @Autowired
    private SecurityLogElasticRepository elasticRepository;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private ThreatAnalysisService threatAnalysisService;

    @Autowired
    private ThreatIncidentRepository threatRepository;


    @KafkaListener(topics = "security-logs", groupId = "log-consumer-group")
    public void consume(String message) {

        repository.save(new SecurityLogEntity(message, LocalDateTime.now()));

        elasticRepository.save(
                new SecurityLogDocument(message, LocalDateTime.now())
        );

        String key = "FAILED_LOGIN_COUNT";

// Increase failed login counter
        Long attempts = redisTemplate.opsForValue().increment(key);

// Set expiry only when first attempt happens
        if (attempts != null && attempts == 1) {
            redisTemplate.expire(key, Duration.ofMinutes(10));
        }

// 🚨 If too many failed attempts → treat as attack
        if (attempts != null && attempts >= 5) {

            String explanation = threatAnalysisService.analyzeLog(
                    "Multiple failed login attempts detected: " + attempts + " attempts. Last log: " + message
            );

            threatRepository.save(
                    new ThreatIncident(
                            "MULTIPLE FAILED LOGINS (" + attempts + " attempts)",
                            explanation,
                            LocalDateTime.now()
                    )
            );
        }

    }



}
