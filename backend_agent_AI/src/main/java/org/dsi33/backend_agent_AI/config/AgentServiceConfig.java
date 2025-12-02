package org.dsi33.backend_agent_AI.config;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.service.AiServices;
import org.dsi33.backend_agent_AI.service.AgentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentServiceConfig {
    @Bean
    public AgentService agentService(ChatLanguageModel chatLanguageModel) {
        return AiServices.create(AgentService.class, chatLanguageModel);
    }
}
