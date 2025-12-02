package org.dsi33.backend_agent_AI.model;

import java.time.LocalDateTime;

public class ChatResponse {
    private String response;
    private String conversationId;
    private boolean success;
    private String error;
    private LocalDateTime timestamp = LocalDateTime.now();

    // Getters and setters
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public String getConversationId() { return conversationId; }
    public void setConversationId(String conversationId) { this.conversationId = conversationId; }
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
