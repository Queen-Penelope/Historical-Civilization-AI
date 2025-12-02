package org.dsi33.backend_agent_AI.controller;

import org.dsi33.backend_agent_AI.model.ChatRequest;
import org.dsi33.backend_agent_AI.model.ChatResponse;
import org.dsi33.backend_agent_AI.service.AgentService;
import org.dsi33.backend_agent_AI.service.RagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    @Autowired private AgentService agentService;
    @Autowired private RagService ragService;

    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        try {
            String conversationId = request.getConversationId() != null ?
                    request.getConversationId() : UUID.randomUUID().toString();
            String context = ragService.findRelevantContext(request.getMessage(), 3);
            String response = agentService.chat(request.getMessage(), context);
            ChatResponse chatResponse = new ChatResponse();
            chatResponse.setResponse(response);
            chatResponse.setConversationId(conversationId);
            chatResponse.setSuccess(true);
            return ResponseEntity.ok(chatResponse);
        } catch (Exception e) {
            ChatResponse errorResponse = new ChatResponse();
            errorResponse.setSuccess(false);
            errorResponse.setError("Error processing request: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }
}
