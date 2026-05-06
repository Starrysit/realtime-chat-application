package com.example.demo.repository;

import com.example.demo.model.ChatMessage;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {

    // Custom query: Finds all messages exchanged between a specific sender and recipient
    List<ChatMessage> findBySenderIdAndRecipientId(String senderId, String recipientId);
}