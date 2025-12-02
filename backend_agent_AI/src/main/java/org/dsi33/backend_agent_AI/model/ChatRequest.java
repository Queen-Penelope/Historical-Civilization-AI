package org.dsi33.backend_agent_AI.model;

public class ChatRequest {
    private String message;
    private String conversationId;

    // Getters and setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getConversationId() { return conversationId; }
    public void setConversationId(String conversationId) { this.conversationId = conversationId; }
}
