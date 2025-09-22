package com.example.demo.service;

import com.example.demo.domain.Conversation;
import com.example.demo.domain.Message;
import com.example.demo.domain.UserAccount;
import com.example.demo.repo.ConversationRepository;
import com.example.demo.repo.MessageRepository;
import com.example.demo.repo.UserAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;
    private final UserAccountRepository userAccountRepository;

    public ChatService(ConversationRepository conversationRepository,
                       MessageRepository messageRepository,
                       UserAccountRepository userAccountRepository) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.userAccountRepository = userAccountRepository;
    }

    @Transactional
    public Conversation startConversation(String username) {
        UserAccount user = userAccountRepository.findByUsername(username)
                .orElseGet(() -> {
                    UserAccount u = new UserAccount();
                    u.setUsername(username);
                    return userAccountRepository.save(u);
                });
        Conversation conv = new Conversation();
        conv.setUser(user);
        return conversationRepository.save(conv);
    }

    @Transactional
    public Message saveUserMessage(UUID conversationId, String content, String language) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow();
        Message msg = new Message();
        msg.setConversation(conversation);
        msg.setSenderType("USER");
        msg.setContent(content);
        msg.setLanguage(language);
        return messageRepository.save(msg);
    }

    @Transactional
    public Message saveBotMessage(UUID conversationId, String content, String language) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow();
        Message msg = new Message();
        msg.setConversation(conversation);
        msg.setSenderType("BOT");
        msg.setContent(content);
        msg.setLanguage(language);
        return messageRepository.save(msg);
    }

    @Transactional(readOnly = true)
    public List<Message> getMessages(UUID conversationId) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow();
        return messageRepository.findByConversationOrderByCreatedAtAsc(conversation);
    }
}