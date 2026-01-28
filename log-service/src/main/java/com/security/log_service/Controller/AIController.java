package com.security.log_service.Controller;

import com.security.log_service.ai.ThreatAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private ThreatAnalysisService threatAnalysisService;

    @PostMapping("/analyze")
    public String analyzeLog(@RequestBody String logMessage) {
        return threatAnalysisService.analyzeLog(logMessage);
    }
}
