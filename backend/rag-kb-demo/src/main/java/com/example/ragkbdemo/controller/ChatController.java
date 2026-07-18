package com.example.ragkbdemo.controller;

import com.example.ragkbdemo.dto.ChatAskRequest;
import com.example.ragkbdemo.service.ChatService;
import com.example.ragkbdemo.vo.ChatAnswerVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/ask")
    public ChatAnswerVO ask(@Valid @RequestBody ChatAskRequest request) {
        return chatService.ask(request);
    }
}
