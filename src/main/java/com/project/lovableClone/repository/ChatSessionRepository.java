package com.project.lovableClone.repository;

import com.project.lovableClone.entity.ChatSession;
import com.project.lovableClone.entity.ChatSessionId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatSessionRepository extends JpaRepository<ChatSession, ChatSessionId> {
}
