package com.example.demo.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Conversation {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false)
    private UserAccount user;

    private UUID clinicianId; // optional link to clinician user directory

    private String status = "active"; // active, escalated, closed

    private boolean botOnly = true;

    private Instant createdAt = Instant.now();

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UserAccount getUser() { return user; }
    public void setUser(UserAccount user) { this.user = user; }
    public UUID getClinicianId() { return clinicianId; }
    public void setClinicianId(UUID clinicianId) { this.clinicianId = clinicianId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public boolean isBotOnly() { return botOnly; }
    public void setBotOnly(boolean botOnly) { this.botOnly = botOnly; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}