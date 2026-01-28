package com.security.log_service.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ThreatAnalysisService {

    private final ChatClient chatClient;

    public ThreatAnalysisService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String analyzeLog(String logMessage) {

        String prompt = """
        You are a cybersecurity analyst.
        Analyze the following security log and explain:
        1. What type of threat it indicates
        2. Why it is risky
        3. What action should be taken

        Log:
        %s
        """.formatted(logMessage);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
