package com.example.demo.websocket;

import java.util.UUID;

public class ChatMessageDto {
    // Conversation identifier
    private UUID conversationId;
    // Text content
    private String text;
    // ISO language code (e.g., en, es, fr)
    private String language;

    public UUID getConversationId() { return conversationId; }
    public void setConversationId(UUID conversationId) { this.conversationId = conversationId; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
}