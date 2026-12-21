package com.project.lovableClone.repository;

import com.project.lovableClone.entity.ChatMessage;
import com.project.lovableClone.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    @Query("""
            SELECT DISTINCT m FROM ChatMessage m
            LEFT JOIN FETCH m.events e
            WHERE m.chatSession = :chatSession
            ORDER BY m.createdAt ASC, e.sequenceOrder ASC
            """)
    List<ChatMessage> findByChatSession(ChatSession chatSession);
}

/**
 * Here without @Query annotation the method will work but also give you an N+1 Query problem
 * Like
 * chat_messages Query 1
 * -> chat_events with chat_message id: 1
 * -> chat_events with chat_message id: 2
 * -> chat_events with chat_message id: 3
 * -> chat_events with chat_message id: 4
 * ->...
 * -> chat_events with chat_message id: N
 **/