package com.jd.chatagent.controller;


import com.jd.chatagent.repository.ChatHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/jd")
public class CustomerServiceController {

    private final ChatHistoryRepository chatHistoryRepository;
    private final ChatClient serviceClient;



    @RequestMapping(value = "/service", produces = "text/html;charset=UTF-8")
    public Flux<String> service(String prompt, String chatId) {
        chatHistoryRepository.save("service", chatId);
        return serviceClient.prompt()
                .user(prompt)
                .advisors(a->a.param(CONVERSATION_ID, chatId))
                .stream()
                .content();
    }


}
