package com.security.log_service.Controller;
import com.security.log_service.Model.SecurityLog;
import com.security.log_service.Service.KafkaProducerService;
import com.security.log_service.entity.SecurityLogEntity;
import com.security.log_service.repository.SecurityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    @Autowired
    private KafkaProducerService producerService;

    @Autowired
    private SecurityLogRepository repository;

    @PostMapping("/send")
    public String sendLog(@RequestParam String username,
                          @RequestParam String action,
                          @RequestParam String ip) {
        //System.out.println("Sending log");

        SecurityLog log = new SecurityLog(
                username,
                action,
                ip,
                LocalDateTime.now().toString()
        );
        //System.out.println("Creating log");
        producerService.sendLog(log.toString());

        return "Log sent to Kafka successfully 🚀";
    }



    @GetMapping("/all")
    public List<SecurityLogEntity> getAllLogs() {
        return repository.findAll();
    }


    @Cacheable(value = "allLogs")
    @GetMapping("/cached/all")
    public List<SecurityLogEntity> getAllLogsCached() {
        return repository.findAll();
    }

    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping("/alerts")
    public String getAlerts() {
        return redisTemplate.opsForValue()
                .get("ALERT:FAILED_LOGIN");
    }

}
