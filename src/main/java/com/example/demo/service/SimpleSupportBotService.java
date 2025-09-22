package com.example.demo.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

@Service
public class SimpleSupportBotService implements BotService {

    private final MessageSource messages;

    @Autowired
    private ResourceLoader resourceLoader;

    @Value("${gemini.api.key}")
    private String apiKey;

    private List<ResponseEntry> responses;

    private Client client;

    public SimpleSupportBotService(MessageSource messages) {
        this.messages = messages;
    }

    @PostConstruct
    private void loadResponses() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            Resource resource = resourceLoader.getResource("classpath:responses.json");
            responses = objectMapper.readValue(resource.getInputStream(), new TypeReference<List<ResponseEntry>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Failed to load responses", e);
        }
        this.client = Client.builder().apiKey(apiKey).build();
    }

    @Override
    public String respond(String userText, String language) {
        Locale locale = language != null ? Locale.forLanguageTag(language) : Locale.ENGLISH;
        // Very basic rule-based response with crisis keyword detection
        String lower = userText == null ? "" : userText.toLowerCase(locale);
        if (lower.contains("suicide") || lower.contains("kill myself") || lower.contains("end my life")) {
            return messages.getMessage("bot.crisis", null, locale);
        }
        if (lower.contains("anxious") || lower.contains("anxiety")) {
            return messages.getMessage("bot.anxiety", null, locale);
        }
        if (lower.contains("sad") || lower.contains("depressed") || lower.contains("down")) {
            return messages.getMessage("bot.sad", null, locale);
        }
        // Check for keyword matches in responses
        for (ResponseEntry entry : responses) {
            boolean match = entry.keywords().stream().anyMatch(k -> lower.contains(k));
            if (entry.subKeywords() != null && !entry.subKeywords().isEmpty()) {
                match = match && entry.subKeywords().stream().anyMatch(k -> lower.contains(k));
            }
            if (match) {
                return entry.response();
            }
        }
        // Acceptance/affirmative for breathing guidance
        if (lower.matches("^(yes|yeah|yep|sure|ok|okay|please|yes please|go ahead|sounds good)[.!?\\s]*$")) {
            return messages.getMessage("bot.breathing.guide", null, locale);
        }
        if (lower.contains("no") || lower.contains("nah") || lower.contains("not really")) {
            return "That's okay. I'm here to listen whenever you want to share more or try something else. What's on your mind?";
        }
        // Use AI for human-like response
        try {
            GenerateContentResponse aiResponse = client.models.generateContent("gemini-1.5-flash", "Respond empathetically as a mental health support bot to: " + userText, null);
            return aiResponse.text();
        } catch (Exception e) {
            return messages.getMessage("bot.generic", null, locale);
        }
    }
}