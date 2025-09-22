package com.example.demo.websocket;

import com.example.demo.domain.Message;
import com.example.demo.service.BotService;
import com.example.demo.service.ChatService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.UUID;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatService chatService;
    private final BotService botService;

    public ChatController(SimpMessagingTemplate messagingTemplate,
                          ChatService chatService,
                          BotService botService) {
        this.messagingTemplate = messagingTemplate;
        this.chatService = chatService;
        this.botService = botService;
    }

    @MessageMapping("/chat")
    public void handleMessage(ChatMessageDto inbound, Principal principal) {
        // For demo: derive username from principal or fallback
        String username = principal != null ? principal.getName() : "guest";
        UUID conversationId = inbound.getConversationId();
        if (conversationId == null) {
            conversationId = chatService.startConversation(username).getId();
        }
        // Persist user's message (encrypted at rest)
        Message saved = chatService.saveUserMessage(conversationId, inbound.getText(), inbound.getLanguage());
        messagingTemplate.convertAndSend("/topic/conversations/" + conversationId,
                new ChatMessagePayload(conversationId, "USER", inbound.getText(), inbound.getLanguage()));

        // Generate bot response
        String reply = botService.respond(inbound.getText(), inbound.getLanguage());
        chatService.saveBotMessage(conversationId, reply, inbound.getLanguage());
        messagingTemplate.convertAndSend("/topic/conversations/" + conversationId,
                new ChatMessagePayload(conversationId, "BOT", reply, inbound.getLanguage()));
    }
}