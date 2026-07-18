package com.example.ragkbdemo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatAskRequest {

    @NotBlank(message = "question must not be blank")
    private String question;

    private String sessionId;
}
