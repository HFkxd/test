package com.jd.chatagent.repository;

import java.util.List;

public interface ChatHistoryRepository {

    void save(String type, String chatId);

    List<String> getChatId(String type);
}
