package org.dsi33.backend_agent_AI.service;

import org.springframework.stereotype.Service;

@Service
public class AgentServiceImpl implements AgentService {

    @Override
    public String chat(String userMessage, String context) {
        // Just a dummy implementation for now
        return "AI says (context=" + context + "): " + userMessage;
    }
}
