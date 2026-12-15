package com.jaca.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Store one serialized JSON conversation window per sessionId using LONGTEXT
 * so tool call requests and database tool payloads never truncate.
 */
@Entity
@Table(name = "chat_memory")
public class ChatMemoryEntity {

    @Id
    @Column(name = "memory_id", nullable = false, length = 255)
    private String memoryId;

    @Column(name = "messages_json", nullable = false, columnDefinition = "LONGTEXT")
    private String messagesJson;

    public ChatMemoryEntity() {
    }

    public ChatMemoryEntity(String memoryId, String messagesJson) {
        this.memoryId = memoryId;
        this.messagesJson = messagesJson;
    }

    // Getters and setters
    public String getMemoryId() {
        return memoryId;
    }

    public void setMemoryId(String memoryId) {
        this.memoryId = memoryId;
    }

    public String getMessagesJson() {
        return messagesJson;
    }

    public void setMessagesJson(String messagesJson) {
        this.messagesJson = messagesJson;
    }
}
