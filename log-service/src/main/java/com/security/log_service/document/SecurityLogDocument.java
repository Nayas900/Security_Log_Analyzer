package com.security.log_service.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.time.LocalDateTime;

@Document(indexName = "security-logs")
public class SecurityLogDocument {

    @Id
    private String id;
    private String message;
    private LocalDateTime timestamp;

    public SecurityLogDocument(String message, LocalDateTime timestamp) {
        this.message = message;
        this.timestamp = timestamp;
    }
}
