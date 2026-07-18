package com.example.ragkbdemo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class KnowledgeDocumentRequest {

    @NotBlank(message = "title must not be blank")
    private String title;

    private String source;

    private String documentType;

    @NotBlank(message = "content must not be blank")
    private String content;
}
