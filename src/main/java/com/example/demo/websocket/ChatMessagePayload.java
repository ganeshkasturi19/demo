package com.example.demo.websocket;

import java.util.UUID;

public class ChatMessagePayload {
    private UUID conversationId;
    private String sender; // USER or BOT
    private String text;
    private String language;

    public ChatMessagePayload() {}
    public ChatMessagePayload(UUID conversationId, String sender, String text, String language) {
        this.conversationId = conversationId;
        this.sender = sender;
        this.text = text;
        this.language = language;
    }

    public UUID getConversationId() { return conversationId; }
    public void setConversationId(UUID conversationId) { this.conversationId = conversationId; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
}