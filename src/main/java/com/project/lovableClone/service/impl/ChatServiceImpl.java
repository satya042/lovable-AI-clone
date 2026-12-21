package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.chat.ChatResponse;
import com.project.lovableClone.entity.ChatMessage;
import com.project.lovableClone.entity.ChatSession;
import com.project.lovableClone.entity.ChatSessionId;
import com.project.lovableClone.mapper.ChatMapper;
import com.project.lovableClone.repository.ChatMessageRepository;
import com.project.lovableClone.repository.ChatSessionRepository;
import com.project.lovableClone.security.AuthUtil;
import com.project.lovableClone.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatServiceImpl implements ChatService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatSessionRepository chatSessionRepository;
    private final AuthUtil authUtil;
    private final ChatMapper chatMapper;

    @Override
    public List<ChatResponse> getProjectChatHistory(Long projectId) {
        Long userId = authUtil.getCurrentUserId();

        ChatSession chatSession = chatSessionRepository.getReferenceById(new ChatSessionId(projectId, userId));

        List<ChatMessage> chatMessageList = chatMessageRepository.findByChatSession(chatSession);

        return chatMapper.fromListOfChatMessage(chatMessageList);
    }
}
