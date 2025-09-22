package com.example.demo.domain;

import com.example.demo.crypto.EncryptedStringAttributeConverter;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Message {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false)
    private Conversation conversation;

    @Column(nullable = false)
    private String senderType; // USER, BOT, CLINICIAN

    @Convert(converter = EncryptedStringAttributeConverter.class)
    @Lob
    private String content; // encrypted

    private String language; // ISO language code

    private Instant createdAt = Instant.now();

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public Conversation getConversation() { return conversation; }
    public void setConversation(Conversation conversation) { this.conversation = conversation; }
    public String getSenderType() { return senderType; }
    public void setSenderType(String senderType) { this.senderType = senderType; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}