package com.security.log_service.repository;

import com.security.log_service.document.SecurityLogDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface SecurityLogElasticRepository
        extends ElasticsearchRepository<SecurityLogDocument, String> {
}
