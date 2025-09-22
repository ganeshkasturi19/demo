package com.example.demo.repo;

import com.example.demo.domain.Conversation;
import com.example.demo.domain.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConversationRepository extends JpaRepository<Conversation, UUID> {
    List<Conversation> findByUser(UserAccount user);
}