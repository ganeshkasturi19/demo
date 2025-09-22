package com.example.demo.web;

import com.example.demo.domain.Conversation;
import com.example.demo.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/conversations")
public class ConversationRestController {

    private final ChatService chatService;

    public ConversationRestController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> start(Principal principal) {
        String username = principal != null ? principal.getName() : "guest";
        Conversation c = chatService.startConversation(username);
        return ResponseEntity.ok(Map.of("id", c.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> get(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("id", id));
    }
}