package com.project.lovableClone.mapper;

import com.project.lovableClone.dto.chat.ChatResponse;
import com.project.lovableClone.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {

    List<ChatResponse> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}
