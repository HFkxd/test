package com.jd.chatagent.repository;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class InMemoryChatHistoryRepository implements ChatHistoryRepository {
    private final Map<String, List<String>> chatHistory = new HashMap<>();

    public void save(String type, String chatId) {
        if (!chatHistory.containsKey(type)) {
            chatHistory.put(type,new ArrayList<>());
        }
        List<String> list = chatHistory.get(type);
        list.add(chatId);
    }

    public List<String> getChatId(String type) {
        List<String> chatIdHistory = chatHistory.get(type);

        return chatIdHistory == null ? new ArrayList<>() : chatIdHistory;
    };
}
