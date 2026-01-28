package com.security.log_service;

import com.security.log_service.repository.SecurityLogElasticRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
class LogServiceApplicationTests {

    @MockitoBean
    private SecurityLogElasticRepository elasticRepository;


    @MockitoBean
    private KafkaTemplate<String, String> kafkaTemplate;

    @Test
	void contextLoads() {
	}

}
