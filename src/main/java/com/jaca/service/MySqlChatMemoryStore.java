package com.jaca.service;

import com.jaca.model.ChatMemoryEntity;
import com.jaca.repository.ChatMemoryRepository;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Using ChatMessageSerializer.messagesToJson and messagesFromJson preserves
 * SystemMessage, UserMessage, AiMessage, ToolExecutionRequest, and ToolExecutionResultMessage
 * faithfully without writing custom Jackson polymorphic serializers.
 */
@Component
public class MySqlChatMemoryStore implements ChatMemoryStore {

    private final ChatMemoryRepository repo;

    public MySqlChatMemoryStore(ChatMemoryRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<ChatMessage> getMessages(Object id) {
        return repo.findById(String.valueOf(id))
                .map(row -> ChatMessageDeserializer.messagesFromJson(row.getMessagesJson()))
                .orElseGet(ArrayList::new);
    }

    @Override
    @Transactional
    public void updateMessages(Object id, List<ChatMessage> history) {
        System.out.println("history size: " + history.size());
        String serialized = ChatMessageSerializer.messagesToJson(history);
        repo.save(new ChatMemoryEntity(String.valueOf(id), serialized));
    }

    @Override
    @Transactional
    public void deleteMessages(Object id) {
        // See Note!
        repo.deleteById(String.valueOf(id));
    }
}

/*
Note:
    Because JpaRepository.deleteById throws an EmptyResultDataAccessException
     if the ID doesn't exist in some Spring Data configurations,
     or no-ops in newer ones, you can make deleteMessages in MySqlChatMemoryStore completely safe
     by checking:
        if (repo.existsById(key))
            repo.deleteById(key);
 */
