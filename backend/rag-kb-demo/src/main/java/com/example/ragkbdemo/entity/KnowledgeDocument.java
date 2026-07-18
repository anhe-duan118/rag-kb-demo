package com.example.ragkbdemo.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class KnowledgeDocument {

    private String id;

    private String title;

    private String source;

    private String documentType;

    private String status;

    private String content;

    private LocalDateTime createdAt;
}
