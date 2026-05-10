package com.jd.chatagent.controller;

import com.jd.chatagent.repository.ChatHistoryRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.ai.content.Media;
import org.springframework.util.MimeType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Objects;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;


@RestController
@RequestMapping("/jd")
public class ChatController {

    private final ChatClient chatClient;

    private final ChatHistoryRepository chatHistoryRepository;

    public ChatController(ChatClient chatClient,
                          @Qualifier("inMemoryChatHistoryRepository") ChatHistoryRepository chatHistoryRepository) {
        this.chatClient = chatClient;
        this.chatHistoryRepository = chatHistoryRepository;
    }

    @RequestMapping(value = "/chat", produces = "text/html;charset=utf-8")
    public Flux<String> chat(@RequestParam("prompt") String prompt,
                             @RequestParam("chatId") String chatId,
                             @RequestParam(value = "files", required = false) List<MultipartFile> files) {

        chatHistoryRepository.save("chat", chatId);

        if (files != null && !files.isEmpty()) {
            List<Media> medias = files.stream().map(
                    file -> new Media(
                            MimeType.valueOf(Objects.requireNonNull(file.getContentType())),
                            file.getResource()
                        )
                    )
                    .toList();
            return chatClient.prompt()
                    .user(p->p.text(prompt).media(medias.toArray(Media[]::new)))
                    .advisors(a -> a.param(CONVERSATION_ID, chatId))
                    .stream()
                    .content();
        }
        return chatClient.prompt()
                .user(prompt)
                .advisors(a -> a.param(CONVERSATION_ID, chatId))
                .stream()
                .content();

    }
}
