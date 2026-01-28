package com.security.log_service.Controller;

import com.security.log_service.dto.ApiResponse;
import com.security.log_service.entity.ThreatIncident;
import com.security.log_service.repository.ThreatIncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/threats")
public class ThreatController {

    @Autowired
    private ThreatIncidentRepository repository;

    @GetMapping
    public ApiResponse<List<ThreatIncident>> getAllThreats() {

        return new ApiResponse<>(
                true,
                repository.findAll(),
                "Threat incidents fetched successfully"
        );
    }

}
